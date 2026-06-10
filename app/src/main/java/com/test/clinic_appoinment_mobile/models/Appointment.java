package com.test.clinic_appoinment_mobile.models;

public class Appointment {
    private String id;
    private String appointmentNumber;
    private String patientId;
    private String doctorId;
    private String appointmentDate;
    private String appointmentTime;
    private String reasonForVisit;
    private String notes;
    private String status;
    private String createdAt;
    private String updatedAt;

    private Patient patient;
    private Doctor doctor;

    public String getId() {
        return id;
    }

    public String getAppointmentNumber() {
        return appointmentNumber;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public String getReasonForVisit() {
        return reasonForVisit;
    }

    public String getNotes() {
        return notes;
    }

    public String getStatus() {
        return status;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }
}