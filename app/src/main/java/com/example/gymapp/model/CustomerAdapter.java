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

/**
 * CustomerAdapter is a custom adapter for the RecyclerView that displays a list of customers.
 * It binds the customer data to the views and handles user actions, such as updating and deleting customers.
 */
public class CustomerAdapter extends RecyclerView.Adapter<CustomerAdapter.CustomerViewHolder> {

    /**
     * An interface for handling user actions on a customer item.
     */
    public interface OnCustomerActionListener {
        /**
         * Called when the user clicks the update button for a customer.
         * @param position The position of the customer in the list.
         */
        void onUpdateCustomer(int position);

        /**
         * Called when the user clicks the delete button for a customer.
         * @param position The position of the customer in the list.
         */
        void onDeleteCustomer(int position);
    }

    // The list of customers to display
    private List<Customer> customerList;
    // The listener for user actions
    private OnCustomerActionListener listener;

    /**
     * Constructor for the CustomerAdapter.
     * @param customerList The list of customers to display.
     * @param listener The listener for user actions.
     */
    public CustomerAdapter(List<Customer> customerList, OnCustomerActionListener listener) {
        this.customerList = customerList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CustomerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the layout for a single customer item
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.user_item, parent, false);
        return new CustomerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CustomerViewHolder holder, int position) {
        // Bind the customer data to the views
        Customer customer = customerList.get(position);
        holder.username.setText(customer.getFirstName());
        holder.phone.setText(customer.getPhone());
        holder.subscriptionDate.setText("End Date: " + customer.getEndDate());

        // Set click listeners for the update and delete buttons
        holder.updateButton.setOnClickListener(v -> listener.onUpdateCustomer(position));
        holder.deleteButton.setOnClickListener(v -> listener.onDeleteCustomer(position));
    }

    @Override
    public int getItemCount() {
        return customerList.size();
    }

    /**
     * CustomerViewHolder is a ViewHolder that holds the views for a single customer item.
     */
    static class CustomerViewHolder extends RecyclerView.ViewHolder {

        // UI elements
        TextView username;
        TextView phone;
        TextView subscriptionDate;
        Button updateButton;
        Button deleteButton;

        public CustomerViewHolder(@NonNull View itemView) {
            super(itemView);
            // Initialize UI elements
            username = itemView.findViewById(R.id.username);
            phone = itemView.findViewById(R.id.phone);
            subscriptionDate = itemView.findViewById(R.id.subscription_date);
            updateButton = itemView.findViewById(R.id.update_button);
            deleteButton = itemView.findViewById(R.id.delete_button);
        }
    }
}
