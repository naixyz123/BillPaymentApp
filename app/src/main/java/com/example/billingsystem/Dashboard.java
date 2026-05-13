// Dashboard.java

package com.example.billingsystem;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.billingsystem.Model.BillModel;
import com.example.billingsystem.Network.ApiClient;
import com.example.billingsystem.Network.ApiService;
import com.example.billingsystem.Network.CustomerResponse;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Dashboard extends AppCompatActivity {

    EditText etName, etMobile;
    Button btnSearch;

    LinearLayout resultLayout;

    TextView tvFullName, tvMobile, tvAddress, tvDemand;
    TableLayout billTable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dashboard);

        etName = findViewById(R.id.etName);
        etMobile = findViewById(R.id.etMobile);
        btnSearch = findViewById(R.id.btnSearch);

        resultLayout = findViewById(R.id.resultLayout);

        tvFullName = findViewById(R.id.tvFullName);
        tvMobile = findViewById(R.id.tvMobile);
        tvAddress = findViewById(R.id.tvAddress);
        tvDemand = findViewById(R.id.tvDemand);

        billTable = findViewById(R.id.billTable);

        btnSearch.setOnClickListener(v -> searchCustomer());
    }

    private void searchCustomer() {

        String name = etName.getText().toString().trim();
        String mobile = etMobile.getText().toString().trim();

        if (name.isEmpty() && mobile.isEmpty()) {
            Toast.makeText(this, "Please enter name or mobile", Toast.LENGTH_SHORT).show();
            return;
        }

        ApiService api = ApiClient.getClient().create(ApiService.class);

        Call<CustomerResponse> call = api.searchCustomer(name, mobile);

        call.enqueue(new Callback<CustomerResponse>() {
            @Override
            public void onResponse(Call<CustomerResponse> call, Response<CustomerResponse> response) {

                if (!response.isSuccessful() || response.body() == null) {
                    Toast.makeText(Dashboard.this, "Customer not found or server error", Toast.LENGTH_SHORT).show();
                    return;
                }

                CustomerResponse res = response.body();

                if (!res.success || res.customer == null) {
                    Toast.makeText(Dashboard.this, "Customer not found", Toast.LENGTH_SHORT).show();
                    resultLayout.setVisibility(View.GONE);
                    return;
                }

                resultLayout.setVisibility(View.VISIBLE);

                tvFullName.setText(res.customer.Fullname);
                tvMobile.setText(res.customer.MobileNo);
                tvAddress.setText(res.customer.AddressName);
                tvDemand.setText(res.customer.demand_type);

                buildBillTable(res.customer.Fullname, res.customer.CUSID, res.bills);
            }

            @Override
            public void onFailure(Call<CustomerResponse> call, Throwable t) {
                Toast.makeText(Dashboard.this, "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void buildBillTable(String fullName, int cusId, List<BillModel> bills) {

        if (billTable.getChildCount() > 1) {
            billTable.removeViews(1, billTable.getChildCount() - 1);
        }

        if (bills == null || bills.isEmpty()) {
            return;
        }

        for (BillModel b : bills) {

            String bid = b.getBillNo();
            String amount = b.getAmount();
            String date = b.getDate();
            String current = b.getCurrentReading();
            String prev = b.getPrevReading();
            int status = b.getPaymentStatus();

            TableRow row = new TableRow(this);
            row.setPadding(0, 5, 0, 5);

            TextView tv1 = createCell(bid);
            TextView tv2 = createCell("₱ " + amount);
            TextView tv3 = createCell(date);
            TextView tv4 = createCell(current != null ? current : "-");
            TextView tv5 = createCell(prev != null ? prev : "-");

            TextView tv6 = new TextView(this);
            tv6.setPadding(14, 14, 14, 14);

            if (status == 0) {
                tv6.setText("UNPAID");
                tv6.setTextColor(Color.parseColor("#D32F2F")); // Red
                row.setBackgroundColor(Color.parseColor("#FFEBEE"));

                row.setOnClickListener(v -> {
                    Intent i = new Intent(this, PaymentActivity.class);
                    i.putExtra("BID", bid);
                    i.putExtra("amount", amount);
                    i.putExtra("cusId", String.valueOf(cusId));
                    i.putExtra("fullName", fullName);
                    startActivity(i);
                });
            } else {
                tv6.setText("PAID");
                tv6.setTextColor(Color.parseColor("#2E7D32")); // Green
                row.setBackgroundColor(Color.parseColor("#E8F5E9"));
            }

            row.addView(tv1);
            row.addView(tv2);
            row.addView(tv3);
            row.addView(tv4);
            row.addView(tv5);
            row.addView(tv6);

            billTable.addView(row);
        }
    }

    private TextView createCell(String text) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setPadding(14, 14, 14, 14);
        tv.setTextColor(Color.BLACK);
        return tv;
    }
}
