package com.hospital.model;

public class Patient {
    private int Patient_ID;
    private String Patient_Name;
    private int Age;
    private String Gender;

    public Patient() {}

    public Patient(int Patient_ID, String Patient_Name, int Age, String Gender) {
        this.Patient_ID = Patient_ID;
        this.Patient_Name = Patient_Name;
        this.Age = Age;
        this.Gender = Gender;
    }

    // Getters & Setters
    public int getPatientId() { return Patient_ID; }
    public void setPatientId(int patientId) { this.Patient_ID = Patient_ID; }
    public String getName() { return Patient_Name; }
    public void setName(String name) { this.Patient_Name = Patient_Name; }
    public int getAge() { return Age; }
    public void setAge(int age) { this.Age = Age; }
    public String getGender() { return Gender; }
    public void setGender(String gender) { this.Gender = Gender; }

    @Override
    public String toString() {
        return "Patient [ID=" + Patient_ID + ", Name=" + Patient_Name + ", Age=" + Age + ", Gender=" + Gender + "]";
    }
}
