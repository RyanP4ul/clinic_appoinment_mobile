package com.test.clinic_appoinment_mobile.models;

import java.util.List;

public class AppoinmentResponse {
    private List<Appointment> data;
    private int total;
    private int page;
    private int pageSize;
    private int totalPages;

    public List<Appointment> getData() {
        return data;
    }

    public int getTotal() {
        return total;
    }

    public int getPage() {
        return page;
    }

    public int getPageSize() {
        return pageSize;
    }

    public int getTotalPages() {
        return totalPages;
    }
}
