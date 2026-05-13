package com.example.billingsystem;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.billingsystem.Network.ApiClient;
import com.example.billingsystem.Network.ApiService;
import com.example.billingsystem.Network.RegisterResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {

    // Make sure these match your XML types
    EditText etEmail, etUsername, etPassword, etConfirmPassword;
    Button btnRegister;
    TextView tvLogin, tvStatusMessage;
    LinearLayout registrationForm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register);

        // =========================
        // INITIALIZE VIEWS (FIXED)
        // =========================
        etEmail = findViewById(R.id.etRegName); // In your XML, the ID is etRegName
        etUsername = findViewById(R.id.etRegUsername);
        etPassword = findViewById(R.id.etRegPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword); // Added this

        btnRegister = findViewById(R.id.btnRegister);
        tvLogin = findViewById(R.id.tvLogin);

        registrationForm = findViewById(R.id.registrationForm);
        tvStatusMessage = findViewById(R.id.tvStatusMessage);

        // =========================
        // REGISTER BUTTON
        // =========================
        btnRegister.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirmPass = etConfirmPassword.getText().toString().trim();

            // VALIDATION
            if (email.isEmpty() || username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.equals(confirmPass)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            btnRegister.setEnabled(false);
            registerUser(username, email, password);
        });

        tvLogin.setOnClickListener(v -> finish());
    }

    private void registerUser(String username, String email, String password) {
        ApiService api = ApiClient.getClient().create(ApiService.class);

        // This sends: username, email, password to your Node.js server
        api.register(username, email, password).enqueue(new Callback<RegisterResponse>() {
            @Override
            public void onResponse(Call<RegisterResponse> call, Response<RegisterResponse> response) {
                btnRegister.setEnabled(true);

                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isSuccess()) {
                        Toast.makeText(RegisterActivity.this, "Success!", Toast.LENGTH_SHORT).show();

                        // UI Transition to success state
                        if (registrationForm != null) registrationForm.setVisibility(View.GONE);
                        if (tvStatusMessage != null) {
                            tvStatusMessage.setVisibility(View.VISIBLE);
                            tvStatusMessage.setText("Registration Successful!\nPlease Login.");
                        }
                    } else {
                        Toast.makeText(RegisterActivity.this, response.body().getMessage(), Toast.LENGTH_LONG).show();
                    }
                } else {
                    Toast.makeText(RegisterActivity.this, "Server Error: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<RegisterResponse> call, Throwable t) {
                btnRegister.setEnabled(true);
                Log.e("API_ERROR", t.getMessage());
                Toast.makeText(RegisterActivity.this, "Network Error: Check Internet/IP Address", Toast.LENGTH_SHORT).show();
            }
        });
    }
}