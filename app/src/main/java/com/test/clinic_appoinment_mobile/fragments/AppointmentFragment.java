package com.test.clinic_appoinment_mobile.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.test.clinic_appoinment_mobile.Cache;
import com.test.clinic_appoinment_mobile.R;
import com.test.clinic_appoinment_mobile.Session;
import com.test.clinic_appoinment_mobile.adapters.AppoinmentAdapter;
import com.test.clinic_appoinment_mobile.adapters.NotificationAdapter;
import com.test.clinic_appoinment_mobile.api.ApiClient;
import com.test.clinic_appoinment_mobile.api.ApiService;
import com.test.clinic_appoinment_mobile.models.AppoinmentResponse;
import com.test.clinic_appoinment_mobile.models.Appointment;
import com.test.clinic_appoinment_mobile.models.Notification;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AppointmentFragment extends Fragment {

    private RecyclerView recyclerView;
    private AppoinmentAdapter adapter;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ApiService apiService = ApiClient.getApiService();

        apiService.getAppoinments(Session.user.getId(), 100).enqueue(new Callback<AppoinmentResponse>() {
            @Override
            public void onResponse(Call<AppoinmentResponse> call, Response<AppoinmentResponse> response) {

                if (response.isSuccessful()) {
                    recyclerView = view.findViewById(R.id.rv_appointments);
                    recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

                    AppoinmentResponse r = response.body();
                    List<Appointment> appointments = r.getData();

                    if (appointments == null)
                    {
                        Log.e("ERROR", "APPOINMENTS IS NULLLLLLLLLLLLLLLLLLLLLL");
                        return;
                    }

                    Log.d("APPOINTMENT LENGTH", "APPOINTMENT LENGTH: " + appointments.size());


//                    adapter = new AppoinmentAdapter(appointments);
//                    recyclerView.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<AppoinmentResponse> call, Throwable t) {
                Log.e("onFailure", t.getMessage());
            }
        });
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_appointment, container, false);
    }
}