package com.qcm;

import java.util.Arrays;
import java.util.List;
import com.qcm.model.*;
import com.qcm.service.ServeurExamens;

public class Main {
    public static void main(String[] args) {
        // 1. Initialisation des profils
        Professeur profJava = new Professeur("Dr. Jean Dupont", "Informatique");
        Etudiant etudiantAlice = new Etudiant("Alice Martin", "Génie Logiciel", "Master 1");
        Etudiant etudiantBob = new Etudiant("Bob Vignaud", "Réseaux", "Licence 3");

        // 2. Création du QCM (Cible : Génie Logiciel, Master 1)
        Qcm qcmJava = new Qcm("Contrôle Continu Java", profJava, "Génie Logiciel", "Master 1");
        
        Question q1 = new Question(
            "Lequel de ces mots-clés définit l'héritage en Java ?", 
            Arrays.asList("implements", "extends", "inherits"), 1
        );
        Question q2 = new Question(
            "Quelle structure empêche l'instanciation d'une classe ?", 
            Arrays.asList("abstract", "static", "final"), 0
        );
        
        qcmJava.ajouterQuestion(q1);
        qcmJava.ajouterQuestion(q2);

        // 3. Enregistrement sur le serveur
        ServeurExamens serveur = new ServeurExamens();
        serveur.publierQcm(qcmJava);

        // 4. Démonstration du filtrage automatique
        System.out.println("--- Test de visibilité des examens ---");
        
        List<Qcm> disposPourAlice = serveur.obtenirQcmsDisponibles(etudiantAlice);
        System.out.println("QCM dispos pour " + etudiantAlice.getNomComplet() + " : " + disposPourAlice.size());
        for (Qcm q : disposPourAlice) {
            System.out.println(" -> " + q.getTitre());
        }

        List<Qcm> disposPourBob = serveur.obtenirQcmsDisponibles(etudiantBob);
        System.out.println("QCM dispos pour " + etudiantBob.getNomComplet() + " : " + disposPourBob.size());

        // 5. Simulation du passage de l'examen par Alice
        System.out.println("\n--- Exécution de l'examen ---");
        int scoreAlice = 0;

        if (q1.verifierReponse(1)) scoreAlice++; // Choix : "extends" (Correct)
        if (q2.verifierReponse(1)) scoreAlice++; // Choix : "static" (Faux)

        serveur.enregistrerScore(etudiantAlice, qcmJava, scoreAlice);
        System.out.println("Alice a fini l'examen.");

        // 6. Visualisation côté Professeur
        serveur.afficherNotesPourProfesseur(profJava);
    }
}