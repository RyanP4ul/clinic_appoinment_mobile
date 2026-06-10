package com.test.clinic_appoinment_mobile;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.test.clinic_appoinment_mobile.activity.MainActivity;
import com.test.clinic_appoinment_mobile.api.ApiClient;
import com.test.clinic_appoinment_mobile.api.ApiService;
import com.test.clinic_appoinment_mobile.models.AuthRequest;
import com.test.clinic_appoinment_mobile.models.User;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.login_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ApiService apiService = ApiClient.getApiService();

        Button btn_login = findViewById(R.id.btnSignIn);

        btn_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                EditText input_email = findViewById(R.id.et_moe);
                EditText input_password = findViewById(R.id.et_password);

                apiService.login(new AuthRequest(input_email.getText().toString(), input_password.getText().toString(), "patient")).enqueue(new Callback<User>() {
                    @Override
                    public void onResponse(Call<User> call, Response<User> response) {

                        if (response.isSuccessful()) {

                            User user = response.body();

                            if (user == null)
                            {
                                Log.e("User not found", "User is null!");
                                return;
                            }

                            Session.user = user;

                            Log.d("USER", "USER ID: " + user.getId());

                            Intent intent = new Intent(LoginActivity.this, MainActivity.class);

                            startActivity(intent);
                            finish();
                        }
                    }

                    @Override
                    public void onFailure(Call<User> call, Throwable t) {
                        Toast.makeText(LoginActivity.this, "Login failed: " + t.getMessage(), Toast.LENGTH_LONG).show();
                        Log.e("onFailure", t.getMessage());
                    }
                });
            }
        });
    }
}