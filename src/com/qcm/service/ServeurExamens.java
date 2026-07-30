package com.qcm.service;

import java.util.ArrayList;
import java.util.List;
import com.qcm.model.Qcm;
import com.qcm.model.Etudiant;
import com.qcm.model.Resultat;
import com.qcm.model.Professeur;

public class ServeurExamens {
    private List<Qcm> listeQcms = new ArrayList<>();
    private List<Resultat> historiqueResultats = new ArrayList<>();

    public void publierQcm(Qcm qcm) {
        listeQcms.add(qcm);
    }

    // Filtre automatique selon la filière et le niveau de l'étudiant
    public List<Qcm> obtenirQcmsDisponibles(Etudiant etudiant) {
        List<Qcm> qcmsFiltres = new ArrayList<>();
        for (Qcm qcm : listeQcms) {
            if (qcm.getCibleFiliere().equalsIgnoreCase(etudiant.getFiliere()) &&
                qcm.getCibleNiveau().equalsIgnoreCase(etudiant.getNiveau())) {
                qcmsFiltres.add(qcm);
            }
        }
        return qcmsFiltres;
    }

    public void enregistrerScore(Etudiant etudiant, Qcm qcm, int score) {
        historiqueResultats.add(new Resultat(etudiant, qcm, score));
    }

    // Affichage des notes pour le professeur propriétaire
    public void afficherNotesPourProfesseur(Professeur prof) {
        System.out.println("\n=======================================================");
        System.out.println("  TABLEAU DES NOTES - ENSEIGNANT : " + prof.getNomComplet().toUpperCase());
        System.out.println("=======================================================");
        
        boolean aucunResultat = true;
        for (Resultat res : historiqueResultats) {
            if (res.getQcm().getProfesseurCreateur().equals(prof)) {
                aucunResultat = false;
                System.out.printf("Examen : %-25s | Étudiant : %-15s | Note : %d/%d\n",
                    res.getQcm().getTitre(),
                    res.getEtudiant().getNomComplet(),
                    res.getScore(),
                    res.getQcm().getQuestions().size()
                );
            }
        }
        
        if (aucunResultat) {
            System.out.println("Aucun résultat enregistré pour vos examens.");
        }
        System.out.println("=======================================================");
    }
}