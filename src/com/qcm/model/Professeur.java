package com.qcm.model;

// Hérite d'Utilisateur
public class Professeur extends Utilisateur {
    private String specialite;

    public Professeur(String nomComplet, String specialite) {
        super(nomComplet); // Appel du constructeur de la classe mère
        this.specialite = specialite;
    }

    public String getSpecialite() {
        return specialite;
    }
}