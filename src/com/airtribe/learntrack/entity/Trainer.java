package com.airtribe.learntrack.entity;

/**
 * Exists mainly to demonstrate inheritance and polymorphism alongside Student.
 */
public class Trainer extends Person {

    private String expertise;

    public Trainer(int id, String firstName, String lastName, String email, String expertise) {
        super(id, firstName, lastName, email);
        this.expertise = expertise;
    }

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (Trainer, " + expertise + ")";
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }
}
