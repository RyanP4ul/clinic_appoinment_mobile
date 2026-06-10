package com.test.clinic_appoinment_mobile.api;

import com.test.clinic_appoinment_mobile.models.AppoinmentResponse;
import com.test.clinic_appoinment_mobile.models.AuthRequest;
import com.test.clinic_appoinment_mobile.models.Notification;
import com.test.clinic_appoinment_mobile.models.User;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiService {

    @POST("api/auth")
    Call<User> login(@Body AuthRequest authRequest);

    @GET("api/notifications")
    Call<List<Notification>> getNotifications();

    @GET("api/appointments")
    Call<AppoinmentResponse> getAppoinments(@Query("patientId") String patientId, @Query("pageSize") int pageSize);

}