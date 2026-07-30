package com.qcm.model;

public class Resultat {
    private Etudiant etudiant;
    private Qcm qcm;
    private int score;

    public Resultat(Etudiant etudiant, Qcm qcm, int score) {
        this.etudiant = etudiant;
        this.qcm = qcm;
        this.score = score;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public Qcm getQcm() {
        return qcm;
    }

    public int getScore() {
        return score;
    }
}