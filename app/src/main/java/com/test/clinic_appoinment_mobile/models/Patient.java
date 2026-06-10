package com.test.clinic_appoinment_mobile.models;

public class Patient {
    private String id;
    private String firstName;
    private String middleName;
    private String lastName;
    private String suffix;
    private String patientNumber;
    private String mobileNumber;

    public String getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getSuffix() {
        return suffix;
    }

    public String getPatientNumber() {
        return patientNumber;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }
}