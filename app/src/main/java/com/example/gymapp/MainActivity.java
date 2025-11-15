package com.example.gymapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gymapp.model.Customer;
import com.example.gymapp.model.CustomerAdapter;

public class MainActivity extends AppCompatActivity implements CustomerAdapter.OnCustomerActionListener {

    private static final int ADD_CUSTOMER_REQUEST = 1;
    private static final int UPDATE_CUSTOMER_REQUEST = 2;
    private CustomerAdapter customerAdapter;
    private String currentUserEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        currentUserEmail = getIntent().getStringExtra("USER_EMAIL");

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Customer Management");

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        customerAdapter = new CustomerAdapter(LoginActivity.getCustomers(), this);
        recyclerView.setAdapter(customerAdapter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.nav_menu, menu);
        menu.findItem(R.id.nav_delete).setVisible(false);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.nav_add) {
            Intent intent = new Intent(this, AddCustomerActivity.class);
            startActivityForResult(intent, ADD_CUSTOMER_REQUEST);
            return true;
        } else if (itemId == R.id.nav_profile) {
            Intent intent = new Intent(this, ProfileActivity.class);
            intent.putExtra("USER_EMAIL", currentUserEmail);
            startActivity(intent);
            return true;
        } else if (itemId == R.id.nav_logout) {
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null) {
            if (requestCode == ADD_CUSTOMER_REQUEST) {
                String firstName = data.getStringExtra("first_name");
                String email = data.getStringExtra("email");
                String phone = data.getStringExtra("phone");
                String initialDate = data.getStringExtra("initial_date");
                String endDate = data.getStringExtra("end_date");

                Customer newCustomer = new Customer(firstName, email, phone, initialDate, endDate);
                LoginActivity.getCustomers().add(newCustomer);
                customerAdapter.notifyDataSetChanged();
            } else if (requestCode == UPDATE_CUSTOMER_REQUEST) {
                int position = data.getIntExtra("customer_position", -1);
                if (position != -1) {
                    Customer customerToUpdate = LoginActivity.getCustomers().get(position);
                    customerToUpdate.setFirstName(data.getStringExtra("first_name"));
                    customerToUpdate.setEmail(data.getStringExtra("email"));
                    customerToUpdate.setPhone(data.getStringExtra("phone"));
                    customerToUpdate.setInitialDate(data.getStringExtra("initial_date"));
                    customerToUpdate.setEndDate(data.getStringExtra("end_date"));
                    customerAdapter.notifyItemChanged(position);
                }
            }
        }
    }

    @Override
    public void onUpdateCustomer(int position) {
        Customer customer = LoginActivity.getCustomers().get(position);
        Intent intent = new Intent(this, UpdateCustomerActivity.class);
        intent.putExtra("customer_position", position);
        intent.putExtra("first_name", customer.getFirstName());
        intent.putExtra("email", customer.getEmail());
        intent.putExtra("phone", customer.getPhone());
        intent.putExtra("initial_date", customer.getInitialDate());
        intent.putExtra("end_date", customer.getEndDate());
        startActivityForResult(intent, UPDATE_CUSTOMER_REQUEST);
    }

    @Override
    public void onDeleteCustomer(int position) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Customer")
                .setMessage("Are you sure you want to delete this customer?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    LoginActivity.getCustomers().remove(position);
                    customerAdapter.notifyItemRemoved(position);
                })
                .setNegativeButton("No", null)
                .show();
    }
}
