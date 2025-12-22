package com.example.gymapp.model;

/**
 * Customer is a data model class that represents a single customer in the application.
 * It holds all the relevant information about a customer, such as their name, email, phone, and subscription dates.
 */
public class Customer {

    private String id;
    private String firstName;
    private String email;
    private String phone;
    private String initialDate;
    private String endDate;

    public Customer() {
        // Default constructor required for calls to DataSnapshot.getValue(Customer.class)
    }

    /**
     * Constructor for the Customer class.
     * @param firstName The customer's first name.
     * @param email The customer's email address.
     * @param phone The customer's phone number.
     * @param initialDate The date the customer's subscription started.
     * @param endDate The date the customer's subscription ends.
     */
    public Customer(String firstName, String email, String phone, String initialDate, String endDate) {
        this.firstName = firstName;
        this.email = email;
        this.phone = phone;
        this.initialDate = initialDate;
        this.endDate = endDate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getInitialDate() {
        return initialDate;
    }

    public void setInitialDate(String initialDate) {
        this.initialDate = initialDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }
}
