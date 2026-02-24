package com.inventory.factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    public static Connection getConnection() {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/inventory_db",
                "root",
                "Raghu@45229"
            );

            System.out.println("✅ DB CONNECTED");
            return con;

        } catch (ClassNotFoundException e) {
            System.out.println("❌ DRIVER NOT FOUND");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ SQL EXCEPTION:");
            e.printStackTrace();
        }

        return null;
    }
}