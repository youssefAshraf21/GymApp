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
import androidx.work.Constraints;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;

import com.example.gymapp.model.Customer;
import com.example.gymapp.model.CustomerAdapter;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

/**
 * MainActivity is the main screen of the application, responsible for displaying and managing the list of customers.
 * It provides options for adding, updating, and deleting customers, as well as navigating to the profile and logout.
 */
public class MainActivity extends AppCompatActivity implements CustomerAdapter.OnCustomerActionListener {

    // Request codes for activities
    private static final int ADD_CUSTOMER_REQUEST = 1;
    private static final int UPDATE_CUSTOMER_REQUEST = 2;

    // UI elements
    private CustomerAdapter customerAdapter;
    private List<Customer> customerList = new ArrayList<>();

    // Data
    private String currentUserEmail;

    // Firebase
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Firebase Firestore
        db = FirebaseFirestore.getInstance();

        // Get the current user's email from the intent
        currentUserEmail = getIntent().getStringExtra("USER_EMAIL");

        // Set up the toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Customer Management");

        // Set up the RecyclerView to display the list of customers
        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        customerAdapter = new CustomerAdapter(customerList, this);
        recyclerView.setAdapter(customerAdapter);

        // Load customers from Firestore
        loadCustomers();

        // Schedule the notification worker
        scheduleNotificationWorker();
    }

    private void scheduleNotificationWorker() {
        Constraints constraints = new Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build();

        OneTimeWorkRequest notificationWorkRequest = new OneTimeWorkRequest.Builder(NotificationWorker.class)
                .setConstraints(constraints)
                .build();

        WorkManager.getInstance(this).enqueue(notificationWorkRequest);
    }

    private void loadCustomers() {
        db.collection("customers")
                .addSnapshotListener((value, e) -> {
                    if (e != null) {
                        // Handle error
                        return;
                    }

                    customerList.clear();
                    for (QueryDocumentSnapshot doc : value) {
                        Customer customer = doc.toObject(Customer.class);
                        customer.setId(doc.getId());
                        customerList.add(customer);
                    }
                    customerAdapter.notifyDataSetChanged();
                });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.nav_menu, menu);
        // Hide the delete button from the menu as it is not needed
        menu.findItem(R.id.nav_delete).setVisible(false);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.nav_add) {
            // Navigate to the AddCustomerActivity
            Intent intent = new Intent(this, AddCustomerActivity.class);
            startActivityForResult(intent, ADD_CUSTOMER_REQUEST);
            return true;
        } else if (itemId == R.id.nav_profile) {
            // Navigate to the ProfileActivity
            Intent intent = new Intent(this, ProfileActivity.class);
            intent.putExtra("USER_EMAIL", currentUserEmail);
            startActivity(intent);
            return true;
        } else if (itemId == R.id.nav_logout) {
            // Navigate to the LoginActivity and close the current activity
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
                // Add a new customer to the list
                String firstName = data.getStringExtra("first_name");
                String email = data.getStringExtra("email");
                String phone = data.getStringExtra("phone");
                String initialDate = data.getStringExtra("initial_date");
                String endDate = data.getStringExtra("end_date");

                Customer newCustomer = new Customer(firstName, email, phone, initialDate, endDate);
                db.collection("customers").add(newCustomer);
            } else if (requestCode == UPDATE_CUSTOMER_REQUEST) {
                // Update an existing customer in the list
                String customerId = data.getStringExtra("customer_id");
                if (customerId != null) {
                    Customer customerToUpdate = new Customer(
                            data.getStringExtra("first_name"),
                            data.getStringExtra("email"),
                            data.getStringExtra("phone"),
                            data.getStringExtra("initial_date"),
                            data.getStringExtra("end_date")
                    );
                    db.collection("customers").document(customerId).set(customerToUpdate);
                }
            }
        }
    }

    @Override
    public void onUpdateCustomer(int position) {
        // Navigate to the UpdateCustomerActivity
        Customer customer = customerList.get(position);
        Intent intent = new Intent(this, UpdateCustomerActivity.class);
        intent.putExtra("customer_id", customer.getId());
        intent.putExtra("first_name", customer.getFirstName());
        intent.putExtra("email", customer.getEmail());
        intent.putExtra("phone", customer.getPhone());
        intent.putExtra("initial_date", customer.getInitialDate());
        intent.putExtra("end_date", customer.getEndDate());
        startActivityForResult(intent, UPDATE_CUSTOMER_REQUEST);
    }

    @Override
    public void onDeleteCustomer(int position) {
        // Show a confirmation dialog before deleting a customer
        new AlertDialog.Builder(this)
                .setTitle("Delete Customer")
                .setMessage("Are you sure you want to delete this customer?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    Customer customer = customerList.get(position);
                    db.collection("customers").document(customer.getId()).delete();
                })
                .setNegativeButton("No", null)
                .show();
    }
}
