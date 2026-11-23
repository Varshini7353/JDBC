package com.xworkz.jdbc.dao;

import com.xworkz.jdbc.dto.Dto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DaoImpl implements Dao{
    @Override
    public void saveDetails(Dto dto) {

        System.out.println("Dao layer");
        System.out.println(dto.getName());

        String url = "jdbc:mysql://localhost:3306/example_db";
        String username = "root";
        String password = "1234";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url, username, password);

            System.out.println("Connection build successfully");

            Statement statement = connection.createStatement();
            String sql = "insert into example_deatils(id,name,price,address,age)values ("+dto.getId()+", '"+dto.getName()+"', "+dto.getPrice()+",'"+dto.getAddress()+"',"+dto.getAge()+")";
            int result = statement.executeUpdate(sql);

            connection.close();
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);


        }
    }
}
