package com.example.billingsystem.Adapter;

// BillAdapter.java


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.billingsystem.Model.BillModel;
import com.example.billingsystem.R;

import java.util.List;

public class BillAdapter
        extends RecyclerView.Adapter<BillAdapter.ViewHolder> {

    List<BillModel> list;

    public BillAdapter(List<BillModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.bill_item,
                        parent,
                        false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        BillModel model = list.get(position);

        holder.tvBillNo.setText(model.getBillNo());
        holder.tvAmount.setText(model.getAmount());
        holder.tvDate.setText(model.getDate());
        holder.tvStatus.setText(model.getStatus());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvBillNo,
                tvAmount,
                tvDate,
                tvStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvBillNo =
                    itemView.findViewById(R.id.tvBillNo);

            tvAmount =
                    itemView.findViewById(R.id.tvAmount);

            tvDate =
                    itemView.findViewById(R.id.tvDate);

            tvStatus =
                    itemView.findViewById(R.id.tvStatus);
        }
    }
}