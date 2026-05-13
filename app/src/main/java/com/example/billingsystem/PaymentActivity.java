package com.example.billingsystem;

import android.app.ProgressDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import com.example.billingsystem.Model.PaymentMethod;
import com.example.billingsystem.Network.ApiClient;
import com.example.billingsystem.Network.ApiService;
import com.example.billingsystem.Network.GenericResponse;
import com.example.billingsystem.Network.PaymentMethodResponse;
import com.example.billingsystem.Network.PaymentRequest;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PaymentActivity extends AppCompatActivity {

    TextView tvFullName, tvBillID, tvAmount;
    EditText etAccountNumber;
    RadioGroup rgPaymentMethod;
    Button btnConfirmPayment;

    String bid, amount, cusId, fullName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.payment);

        tvFullName = findViewById(R.id.tvFullName);
        tvBillID = findViewById(R.id.tvBillID);
        tvAmount = findViewById(R.id.tvAmount);
        etAccountNumber = findViewById(R.id.etAccountNumber);
        rgPaymentMethod = findViewById(R.id.rgPaymentMethod);
        btnConfirmPayment = findViewById(R.id.btnConfirmPayment);

        bid = getIntent().getStringExtra("BID");
        amount = getIntent().getStringExtra("amount");
        cusId = getIntent().getStringExtra("cusId");
        fullName = getIntent().getStringExtra("fullName");

        tvFullName.setText(fullName != null ? fullName : "N/A");
        tvBillID.setText("Bill ID: #" + (bid != null ? bid : "N/A"));
        tvAmount.setText("₱ " + (amount != null ? amount : "0.00"));

        btnConfirmPayment.setOnClickListener(v -> startPaymentFlow());

        fetchPaymentMethods();
    }

    private void fetchPaymentMethods() {
        ApiService api = ApiClient.getClient().create(ApiService.class);
        api.getPaymentMethods().enqueue(new Callback<PaymentMethodResponse>() {
            @Override
            public void onResponse(Call<PaymentMethodResponse> call, Response<PaymentMethodResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    PaymentMethodResponse res = response.body();
                    if (res.success && res.data != null) {
                        displayPaymentMethods(res.data);
                    } else {
                        Toast.makeText(PaymentActivity.this, "No payment methods available", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(PaymentActivity.this, "Failed to load payment methods", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<PaymentMethodResponse> call, Throwable t) {
                Toast.makeText(PaymentActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void displayPaymentMethods(List<PaymentMethod> methods) {
        rgPaymentMethod.removeAllViews();
        for (PaymentMethod method : methods) {
            RadioButton rb = new RadioButton(this);
            rb.setText(method.getName());
            // Use the POID from database as the ID for the RadioButton
            rb.setId(method.getId());
            rb.setPadding(20, 30, 20, 30);
            rb.setTextSize(16);
            rb.setTextColor(Color.BLACK);
            
            RadioGroup.LayoutParams params = new RadioGroup.LayoutParams(
                    RadioGroup.LayoutParams.MATCH_PARENT, RadioGroup.LayoutParams.WRAP_CONTENT);
            params.setMargins(0, 0, 0, 20);
            rb.setLayoutParams(params);
            rb.setBackgroundResource(R.drawable.payment_item_bg);

            rgPaymentMethod.addView(rb);
        }
    }

    private void startPaymentFlow() {
        String accountNumber = etAccountNumber.getText().toString().trim();
        int selectedOptionId = rgPaymentMethod.getCheckedRadioButtonId();

        if (accountNumber.isEmpty()) {
            etAccountNumber.setError("Account number required");
            return;
        }

        if (accountNumber.length() < 11) {
            etAccountNumber.setError("Enter a valid 11-digit number");
            return;
        }

        if (selectedOptionId == -1) {
            Toast.makeText(this, "Please select a payment method", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton rb = findViewById(selectedOptionId);
        String methodName = rb.getText().toString();

        ProgressDialog pd = new ProgressDialog(this);
        pd.setTitle("Connecting to " + methodName);
        pd.setMessage("Securing connection...");
        pd.setCancelable(false);
        pd.show();

        new Handler().postDelayed(() -> {
            pd.setMessage("Verifying account " + accountNumber + "...");
            new Handler().postDelayed(() -> {
                pd.dismiss();
                confirmPaymentOnServer(selectedOptionId, methodName, accountNumber);
            }, 2000);
        }, 2000);
    }

    private void confirmPaymentOnServer(int paymentOptionId, String methodName, String accountNumber) {
        ApiService api = ApiClient.getClient().create(ApiService.class);
        
        // Use PaymentRequest with bill_id (bid) and payment_option_id
        PaymentRequest request = new PaymentRequest(bid, amount, paymentOptionId, accountNumber);

        api.createPayment(request).enqueue(new Callback<GenericResponse>() {
            @Override
            public void onResponse(Call<GenericResponse> call, Response<GenericResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    GenericResponse res = response.body();
                    if (res.success) {
                        showSuccessDialog(methodName, accountNumber);
                    } else {
                        Toast.makeText(PaymentActivity.this, "Payment Failed: " + res.message, Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(PaymentActivity.this, "Server Error", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<GenericResponse> call, Throwable t) {
                Toast.makeText(PaymentActivity.this, "Network Error", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showSuccessDialog(String method, String accountNumber) {
        new AlertDialog.Builder(this)
                .setTitle("Payment Successful")
                .setMessage("Amount: ₱ " + amount + "\nMethod: " + method + "\nAccount: " + accountNumber)
                .setPositiveButton("OK", (dialog, which) -> {
                    setResult(RESULT_OK); // ✅ Set result to OK so Dashboard knows to refresh
                    finish();
                })
                .setCancelable(false)
                .show();
    }
}
