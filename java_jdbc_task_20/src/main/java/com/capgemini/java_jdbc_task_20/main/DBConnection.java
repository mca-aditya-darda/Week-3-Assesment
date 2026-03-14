package com.capgemini.java_jdbc_task_20.main;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/jdbc_task_20_db",
                    "root",
                    "root"
            );

        } catch(Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}