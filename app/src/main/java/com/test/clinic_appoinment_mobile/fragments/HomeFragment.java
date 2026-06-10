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
import android.widget.Toast;

import com.test.clinic_appoinment_mobile.Cache;
import com.test.clinic_appoinment_mobile.R;
import com.test.clinic_appoinment_mobile.adapters.NotificationAdapter;
import com.test.clinic_appoinment_mobile.api.ApiClient;
import com.test.clinic_appoinment_mobile.api.ApiService;
import com.test.clinic_appoinment_mobile.models.Notification;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeFragment extends Fragment {

    private RecyclerView recyclerView;
    private NotificationAdapter adapter;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ApiService apiService = ApiClient.getApiService();

        apiService.getNotifications().enqueue(new Callback<List<Notification>>() {
            @Override
            public void onResponse(Call<List<Notification>> call, Response<List<Notification>> response) {

                if (response.isSuccessful()) {
                    Cache.notificationList = response.body();

                    recyclerView = view.findViewById(R.id.rv_notif);
                    recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

                    adapter = new NotificationAdapter(Cache.notificationList);
                    recyclerView.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<Notification>> call, Throwable t) {
                Log.e("onFailure", t.getMessage());
            }
        });
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home, container, false);
    }
}