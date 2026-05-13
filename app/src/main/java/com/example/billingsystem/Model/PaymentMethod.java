package com.example.billingsystem.Model;

import com.google.gson.annotations.SerializedName;

public class PaymentMethod {
    @SerializedName("POID")
    private int id;
    
    @SerializedName("paymentMethod")
    private String name;

    @SerializedName("currStatus")
    private String status;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }
}
