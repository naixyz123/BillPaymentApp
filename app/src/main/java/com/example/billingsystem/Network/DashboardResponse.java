package com.example.billingsystem.Network;

import com.example.billingsystem.Model.Customer;

import org.json.JSONArray;

public class DashboardResponse {
    public boolean success;
    public String message;
    public Customer customer;
    public JSONArray bills;

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public JSONArray getBills() {
        return bills;
    }

    public void setBills(JSONArray bills) {
        this.bills = bills;
    }
}