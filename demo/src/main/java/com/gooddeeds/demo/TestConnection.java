package com.gooddeeds.demo;

import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://192.168.1.7:5432/deedtracker";
        String user = "brunuzzu";
        String password = "brunuzzu";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connesso correttamente a PostgreSQL!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}