package com.test.clinic_appoinment_mobile.api;

import com.test.clinic_appoinment_mobile.Session;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class AuthInterceptor implements Interceptor {

    @Override
    public Response intercept(Chain chain) throws IOException {

        Request.Builder request = chain.request().newBuilder();

//        if (Session.user != null && Session.user.getToken() != null)
//        {
//            request.addHeader("Authorization", "Bearer " + Session.user.getToken());
//        }

        return chain.proceed(request.build());
    }
}