package com.example.billingsystem.Network;

import com.example.billingsystem.Model.PaymentMethod;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.Body;

public interface ApiService {

    @FormUrlEncoded
    @POST("login")
    Call<LoginResponse> login(
            @Field("username") String username,
            @Field("password") String password
    );

    @FormUrlEncoded
    @POST("register")
    Call<RegisterResponse> register(
            @Field("username") String username,
            @Field("email") String email,
            @Field("password") String password
    );

    @GET("bill/customer/{id}")
    Call<BillResponse> getBills(
            @Path("id") int customerId
    );

    @GET("dashboard/customer")
    Call<CustomerResponse> searchCustomer(
            @Query("name") String name,
            @Query("mobile") String mobile
    );

    // Fixed endpoint to match server.js "/payment-methods"
    // Changed return type to PaymentMethodResponse to match { success, data } structure
    @GET("payment-methods")
    Call<PaymentMethodResponse> getPaymentMethods();

    @POST("payment/create")
    Call<GenericResponse> createPayment(@Body PaymentRequest request);
}