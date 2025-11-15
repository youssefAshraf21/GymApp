package com.example.gymapp.model;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gymapp.R;

import java.util.List;

public class CustomerAdapter extends RecyclerView.Adapter<CustomerAdapter.CustomerViewHolder> {

    public interface OnCustomerActionListener {
        void onUpdateCustomer(int position);
        void onDeleteCustomer(int position);
    }

    private List<Customer> customerList;
    private OnCustomerActionListener listener;

    public CustomerAdapter(List<Customer> customerList, OnCustomerActionListener listener) {
        this.customerList = customerList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CustomerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.user_item, parent, false);
        return new CustomerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CustomerViewHolder holder, int position) {
        Customer customer = customerList.get(position);
        holder.username.setText(customer.getFirstName());
        holder.phone.setText(customer.getPhone());
        holder.subscriptionDate.setText("End Date: " + customer.getEndDate());

        holder.updateButton.setOnClickListener(v -> listener.onUpdateCustomer(position));
        holder.deleteButton.setOnClickListener(v -> listener.onDeleteCustomer(position));
    }

    @Override
    public int getItemCount() {
        return customerList.size();
    }

    static class CustomerViewHolder extends RecyclerView.ViewHolder {

        TextView username;
        TextView phone;
        TextView subscriptionDate;
        Button updateButton;
        Button deleteButton;

        public CustomerViewHolder(@NonNull View itemView) {
            super(itemView);
            username = itemView.findViewById(R.id.username);
            phone = itemView.findViewById(R.id.phone);
            subscriptionDate = itemView.findViewById(R.id.subscription_date);
            updateButton = itemView.findViewById(R.id.update_button);
            deleteButton = itemView.findViewById(R.id.delete_button);
        }
    }
}
