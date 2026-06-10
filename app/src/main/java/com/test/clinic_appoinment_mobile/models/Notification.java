package com.test.clinic_appoinment_mobile.models;

import java.util.Date;

public class Notification {
    private String id;
    private String type;
    private String message;
    private String appointmentId;
    private String patientId;
    private boolean isRead;
    private Date createdAt;
    private Date updatedAt;

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public String getPatientId() {
        return patientId;
    }

    public boolean isRead() {
        return isRead;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }
}
