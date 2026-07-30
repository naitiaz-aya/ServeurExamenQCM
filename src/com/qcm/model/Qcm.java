package com.qcm.model;

import java.util.ArrayList;
import java.util.List;

public class Qcm {
    private String titre;
    private Professeur professeurCreateur;
    private List<Question> questions;
    private String cibleFiliere;
    private String cibleNiveau;

    public Qcm(String titre, Professeur professeurCreateur, String cibleFiliere, String cibleNiveau) {
        this.titre = titre;
        this.professeurCreateur = professeurCreateur;
        this.cibleFiliere = cibleFiliere;
        this.cibleNiveau = cibleNiveau;
        this.questions = new ArrayList<>();
    }

    public void ajouterQuestion(Question q) {
        this.questions.add(q);
    }

    public String getTitre() {
        return titre;
    }

    public Professeur getProfesseurCreateur() {
        return professeurCreateur;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public String getCibleFiliere() {
        return cibleFiliere;
    }

    public String getCibleNiveau() {
        return cibleNiveau;
    }
}