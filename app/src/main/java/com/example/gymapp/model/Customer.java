package com.example.gymapp.model;

public class Customer {

    private String firstName;
    private String email;
    private String phone;
    private String initialDate;
    private String endDate;

    public Customer(String firstName, String email, String phone, String initialDate, String endDate) {
        this.firstName = firstName;
        this.email = email;
        this.phone = phone;
        this.initialDate = initialDate;
        this.endDate = endDate;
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
