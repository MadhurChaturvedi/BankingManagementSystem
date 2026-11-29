
package com.banking.model;

public class Customer {
    private int customerId;
    private String name;
    private String email;
    private String phone;
    private String passwordHash;

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }


    public Customer(String name, String email,
                    String phone, String passwordHash) {

        this.name = name;
        this.email = email;
        this.phone = phone;
        this.passwordHash = passwordHash;
    }
}
