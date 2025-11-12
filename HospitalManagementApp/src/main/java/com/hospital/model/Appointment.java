package com.hospital.model;

public class Appointment {
    private int Appointment_ID;
    private int Doctor_ID;
    private int Patient_ID;
    private String Appointment_Date;

    public Appointment() {}

    public Appointment(int appointmentId, int doctorId, int patientId, String date) {
        this.Appointment_ID = appointmentId;
        this.Doctor_ID = doctorId;
        this.Patient_ID = patientId;
        this.Appointment_Date = date;
    }

    // Getters & Setters
    public int getAppointmentId() { return Appointment_ID; }
    public void setAppointmentId(int appointmentId) { this.Appointment_ID = appointmentId; }
    public int getDoctorId() { return Doctor_ID; }
    public void setDoctorId(int doctorId) { this.Doctor_ID = doctorId; }
    public int getPatientId() { return Patient_ID; }
    public void setPatientId(int patientId) { this.Patient_ID = patientId; }
    public String getDate() { return Appointment_Date; }
    public void setDate(String date) { this.Appointment_Date = date; }

    @Override
    public String toString() {
        return "Appointment [ID=" + Appointment_ID + ", DoctorID=" + Doctor_ID +
               ", PatientID=" + Patient_ID + ", Date=" + Appointment_Date + "]";
    }
}
