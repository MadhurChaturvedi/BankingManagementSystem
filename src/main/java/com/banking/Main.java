package com.banking;

import com.banking.config.DatabaseConnection;
import com.banking.dao.CustomerDAO;
import com.banking.model.Customer;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        Customer customer = new Customer(
                "Rahul", "rahul@gmail.com",
                "9876543210", "temporary_hash");

        CustomerDAO dao = new CustomerDAO();
        boolean saved = dao.registerCustomer(customer);
        System.out.println(saved ? "Customer saved!" : "Save failed!");

        try (Connection con = DatabaseConnection.getConnection()) {
            System.out.println("Database Connected Successfully!");
        } catch (SQLException e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }
    }
}