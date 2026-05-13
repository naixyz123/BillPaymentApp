package com.example.billingsystem.Network;

import com.example.billingsystem.Model.BillModel;

import java.util.List;

public class BillResponse {
    private boolean success;
    private List<BillModel> data;

    public boolean isSuccess() {
        return success;
    }

    public List<BillModel> getData() {
        return data;
    }
}