package com.example.billingsystem.Network;

import com.example.billingsystem.Model.PaymentMethod;
import java.util.List;

public class PaymentMethodResponse {
    public boolean success;
    public String message;
    public List<PaymentMethod> data;
}
