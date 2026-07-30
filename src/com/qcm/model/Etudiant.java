package com.qcm.model;

// Hérite d'Utilisateur
public class Etudiant extends Utilisateur {
    private String filiere;
    private String niveau;

    public Etudiant(String nomComplet, String filiere, String niveau) {
        super(nomComplet);
        this.filiere = filiere;
        this.niveau = niveau;
    }

    public String getFiliere() {
        return filiere;
    }

    public String getNiveau() {
        return niveau;
    }
}