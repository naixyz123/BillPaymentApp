package com.example.billingsystem.Network;

import com.example.billingsystem.Model.BillModel;
import com.example.billingsystem.Model.Customer;

import java.util.List;



public class CustomerResponse {

    public boolean success;

    public Customer customer;

    public List<BillModel> getBills() {
        return bills;
    }

    public void setBills(List<BillModel> bills) {
        this.bills = bills;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public List<BillModel> bills;
}