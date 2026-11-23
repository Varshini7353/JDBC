package com.xworkz.products.dao;

import com.xworkz.products.dto.ProductDto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DaoImpl implements ProductDao{
    @Override
    public void saveProductInfo(ProductDto dto) {

        System.out.println("Now we are Dao layer");
        System.out.println(dto.getId());

        String url = "jdbc:mysql://localhost:3306/product_info_db";
        String username = "root";
        String password ="1234";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url, username, password);

            System.out.println("Connection build successfully");

            Statement statement =connection.createStatement();
            String sql = "insert into product_details(id, quantity, discount,price,isDiscountAvailable, phone ,productGrade,productRating)values("+dto.getId()+" , "+dto.getQuantity()+", "+dto.getDiscount()+" ,"+dto.getPrice()+", "+dto.isDiscountAvailable()+","+dto.getPhone()+",'"+dto.getProductGrade()+"',"+dto.getProductRating()+")";
            int result = statement.executeUpdate(sql);
            System.out.println(result);

            connection.close();

        }catch (ClassNotFoundException | SQLException e){
            throw new RuntimeException(e);
        }

    }
}
