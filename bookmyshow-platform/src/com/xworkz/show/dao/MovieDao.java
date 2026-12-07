package com.xworkz.show.dao;

import com.xworkz.show.dto.MovieDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDao implements MoviesDao {

    String url = "jdbc:mysql://localhost:3306/bookmyshow_db";
    String username = "root";
    String password = "1234";


    @Override
    public String saveMoviesInfo(MovieDto movieDto) {
        System.out.println("Dao layer");
        //System.out.println(movieDto.getMovieId());

        int result = 0;
        Connection connection = null;
        Statement statement = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, username, password);

            System.out.println("Connection build successfully");

            statement = connection.createStatement();
            String sql = "insert into movies_info(movieId,movieName,ratings,price,language,directorName) values (" + movieDto.getMovieId() + ",'" + movieDto.getMovieName() + "'," + movieDto.getRatings() + "," + movieDto.getPrice() + ",'" + movieDto.getLanguage() + "','" + movieDto.getDirectorName() + "')";
            result = statement.executeUpdate(sql);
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
                if (result > 0) {
                    return "Movies saved successfully";
                } else {
                    return "movie not saved ";
                }
            } catch (SQLException e) {
                throw new RuntimeException();
            }

        }


    }

    @Override
    public List<MovieDto> readMovieDetails() {

        List<MovieDto> movieDtoList = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(url, username, password);

            Statement statement = connection.createStatement();

            String sql = "select * from movies_info";

            ResultSet row = statement.executeQuery(sql);

            while (row.next()) {

                MovieDto movieDto = new MovieDto();

                movieDto.setMovieId(row.getInt(1));
                movieDto.setMovieName(row.getString(2));
                movieDto.setRatings(row.getDouble(3));
                movieDto.setPrice(row.getDouble(4));
                movieDto.setLanguage(row.getString(5));
                movieDto.setDirectorName(row.getString(6));

                movieDtoList.add(movieDto);
            }

            return movieDtoList;

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }
}


