package com.xworkz.movies.dao;

import com.xworkz.movies.dto.NetflixDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NetflixDaoImpl implements NetflixDao {

    String url = "jdbc:mysql://localhost:3306/netflix_db";
    String username = "root";
    String password = "1234";

    @Override
    public String saveMovies(NetflixDto netflixDto) {
        System.out.println("Dao layer");
        System.out.println(netflixDto.getId());


        Connection connection = null;
        Statement statement = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, username, password);

            System.out.println("Connection build successfully");

            statement = connection.createStatement();
            String sql = "insert into movies_data(id,username,email,password,movieName,ratings,releaseYear) values (" + netflixDto.getId() + ", '" + netflixDto.getUsername() + "','" + netflixDto.getEmail() + "', '" + netflixDto.getPassword() + "' ,'" + netflixDto.getMovieName() + "'," + netflixDto.getRatings() + ", " + netflixDto.getReleaseYear() + ")";
            int result = statement.executeUpdate(sql);
            System.out.println(result);


        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (statement != null) {
                    statement.close();
                }
                if (connection != null) {
                    connection.close();
                }
                System.out.println("Connection and statement closed");
            } catch (SQLException e) {
                throw new RuntimeException();
            }

        }
        return "Movies saved successfully";
    }

    @Override
    public List<NetflixDto> readDetails() {
        List<NetflixDto> netflixDtoList = new ArrayList<>();


        Connection connection = null;
        Statement statement = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
             connection = DriverManager.getConnection(url, username, password);

            System.out.println("Read started");

             statement = connection.createStatement();
            String sql = "select * from movies_data";
            ResultSet row = statement.executeQuery(sql);

            while (row.next()) {
                NetflixDto netflixDto = new NetflixDto();
                netflixDto.setId(row.getInt(1));
                netflixDto.setUsername(row.getString(2));
                netflixDto.setEmail(row.getString(3));
                netflixDto.setPassword(row.getString(4));
                netflixDto.setMovieName(row.getString(5));
                netflixDto.setRatings(row.getDouble(6));
                netflixDto.setReleaseYear(row.getInt(7));
                netflixDtoList.add(netflixDto);

            }
            return netflixDtoList;

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);

        }finally {
            try {
                if(connection!=null){
                    connection.close();
                }
                if(statement!=null){
                    statement.close();
                }
            }catch (SQLException e){
                throw new RuntimeException();
            }
        }

    }
}
