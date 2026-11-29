
package com.banking;

import com.banking.config.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        try {

            Connection con =
                    DatabaseConnection.getConnection();

            System.out.println("Database Connected Successfully!");

            con.close();

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");

            e.printStackTrace();
        }
    }
}
