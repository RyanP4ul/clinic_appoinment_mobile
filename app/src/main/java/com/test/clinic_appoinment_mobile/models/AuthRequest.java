package com.test.clinic_appoinment_mobile.models;

public class AuthRequest {
    private String mobileOrEmail;
    private String password;
    private String loginType;

    public AuthRequest(String mobileOrEmail, String password, String loginType) {
        this.mobileOrEmail = mobileOrEmail;
        this.password = password;
        this.loginType = loginType;
    }
}
