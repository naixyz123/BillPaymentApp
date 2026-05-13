package com.example.billingsystem.Model;

import com.google.gson.annotations.SerializedName;

public class BillModel {

    @SerializedName("BID")
    private String billNo;

    @SerializedName("Bamount")
    private String amount;

    @SerializedName("BDate")
    private String date;

    @SerializedName("payment_status")
    private int paymentStatus;

    @SerializedName("Current_Reading")
    private String currentReading;

    @SerializedName("Prev_Reading")
    private String prevReading;

    public BillModel(String billNo, String amount, String date, int paymentStatus, String currentReading, String prevReading) {
        this.billNo = billNo;
        this.amount = amount;
        this.date = date;
        this.paymentStatus = paymentStatus;
        this.currentReading = currentReading;
        this.prevReading = prevReading;
    }

    public String getBillNo() {
        return billNo;
    }

    public String getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }

    public int getPaymentStatus() {
        return paymentStatus;
    }

    public String getCurrentReading() {
        return currentReading;
    }

    public String getPrevReading() {
        return prevReading;
    }

    public String getStatus() {
        return (paymentStatus == 1) ? "PAID" : "UNPAID";
    }
}