package com.qcm.model;

// Classe mère abstraite (Concept d'Héritage)
public abstract class Utilisateur {
    protected String nomComplet;

    public Utilisateur(String nomComplet) {
        this.nomComplet = nomComplet;
    }

    public String getNomComplet() {
        return nomComplet;
    }
}