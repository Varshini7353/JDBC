
package com.xworkz.showroom.jdbcTask;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class CallableStatementExample {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbc_callable_db";
        String userName = "root";
        String password = "your_password";

        String sql = "{call getStudentDetails(?)}";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection =
                         DriverManager.getConnection(url, userName, password);

                 CallableStatement callableStatement =
                         connection.prepareCall(sql)) {

                callableStatement.setInt(1, 1);

                try (ResultSet resultSet = callableStatement.executeQuery()) {

                    while (resultSet.next()) {
                        System.out.println("Student ID: "
                                + resultSet.getInt("studentId"));

                        System.out.println("Student Name: "
                                + resultSet.getString("studentName"));

                        System.out.println("Course: "
                                + resultSet.getString("course"));

                        System.out.println("Fees: "
                                + resultSet.getDouble("fees"));
                    }
                }
            }

        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}