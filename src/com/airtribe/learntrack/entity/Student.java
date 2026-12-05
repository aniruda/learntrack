package com.airtribe.learntrack.entity;

public class Student extends Person {

    private String batch;
    private boolean active;

    public Student() {
        super();
        this.active = true;
    }

    /** Constructor without email (constructor overloading). */
    public Student(int id, String firstName, String lastName, String batch) {
        super(id, firstName, lastName);
        this.batch = batch;
        this.active = true;
    }

    /** Constructor with email (constructor overloading). */
    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (Student, Batch: " + batch + ")";
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        String email = getEmail() == null ? "-" : getEmail();
        return String.format("[%d] %-25s | Email: %-25s | Batch: %-8s | %s",
                getId(), getFirstName() + " " + getLastName(), email, batch,
                active ? "ACTIVE" : "INACTIVE");
    }
}
