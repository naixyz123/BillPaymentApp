package com.example.billingsystem.Network;

import com.google.gson.annotations.SerializedName;

public class PaymentRequest {

    @SerializedName("bill_id")
    private String billId;

    @SerializedName("amount")
    private String amount;

    @SerializedName("payment_option_id")
    private int paymentOptionId;

    @SerializedName("account_number")
    private String accountNumber;

    public PaymentRequest(String billId, String amount, int paymentOptionId, String accountNumber) {
        this.billId = billId;
        this.amount = amount;
        this.paymentOptionId = paymentOptionId;
        this.accountNumber = accountNumber;
    }

    public String getBillId() {
        return billId;
    }

    public String getAmount() {
        return amount;
    }

    public int getPaymentOptionId() {
        return paymentOptionId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}