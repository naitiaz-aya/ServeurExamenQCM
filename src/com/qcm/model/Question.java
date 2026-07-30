package com.qcm.model;

import java.util.List;

public class Question {
    private String enonce;
    private List<String> choix;
    private int indexBonneReponse; // Index du choix correct (0, 1 ou 2)

    public Question(String enonce, List<String> choix, int indexBonneReponse) {
        this.enonce = enonce;
        this.choix = choix;
        this.indexBonneReponse = indexBonneReponse;
    }

    public String getEnonce() {
        return enonce;
    }

    public List<String> getChoix() {
        return choix;
    }

    public boolean verifierReponse(int choixEtudiant) {
        return choixEtudiant == indexBonneReponse;
    }
}