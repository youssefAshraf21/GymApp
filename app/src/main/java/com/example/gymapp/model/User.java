package com.example.gymapp.model;

/**
 * User is a data model class that represents a single administrator in the application.
 * It holds the credentials for the admin user.
 */
public class User {

    // The user's first name
    private String firstName;
    // The user's email address
    private String email;
    // The user's password
    private String password;
    // The user's phone number (currently not in use)
    private String phone;
    // The user's subscription date (currently not in use)
    private String subscriptionDate;

    /**
     * Constructor for the User class.
     * @param firstName The user's first name.
     * @param email The user's email address.
     * @param password The user's password.
     * @param phone The user's phone number.
     * @param subscriptionDate The user's subscription date.
     */
    public User(String firstName, String email, String password, String phone, String subscriptionDate) {
        this.firstName = firstName;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.subscriptionDate = subscriptionDate;
    }

    // Getters and setters for the user's properties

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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSubscriptionDate() {
        return subscriptionDate;
    }

    public void setSubscriptionDate(String subscriptionDate) {
        this.subscriptionDate = subscriptionDate;
    }
}
