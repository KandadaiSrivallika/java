package com.plagiarism;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/plagiarismDB",
                    "root",
                    "Mysql@12345"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}