
package com.xworkz.pg.pgrentDao;

import com.xworkz.pg.pgrentdto.PgRentDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PgRentDaoImpl implements PgRentDao {

    String url = "jdbc:mysql://localhost:3306/pg_rent_management";
    String username = "root";
    String password = "1234";


    @Override
    public int savePgRentDetails(PgRentDto pgRentDto) {

        int result = 0;

        String sql = "INSERT INTO pg_rent_details " +
                "(pgName, ownerName, location, monthlyRent, sharingType, " +
                "availableRooms, foodAvailable, tenantName, advanceAmount, " +
                "paymentStatus, paymentMode) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, username, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                preparedStatement.setString(1, pgRentDto.getPgName());
                preparedStatement.setString(2, pgRentDto.getOwnerName());
                preparedStatement.setString(3, pgRentDto.getLocation());
                preparedStatement.setDouble(4, pgRentDto.getMonthlyRent());
                preparedStatement.setString(5, pgRentDto.getSharingType());
                preparedStatement.setInt(6, pgRentDto.getAvailableRooms());
                preparedStatement.setBoolean(7, pgRentDto.isFoodAvailable());
                preparedStatement.setString(8, pgRentDto.getTenantName());
                preparedStatement.setDouble(9, pgRentDto.getAdvanceAmount());
                preparedStatement.setString(10, pgRentDto.getPaymentStatus());
                preparedStatement.setString(11, pgRentDto.getPaymentMode());

                result = preparedStatement.executeUpdate();
            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

        return result;
    }


    @Override
    public PgRentDto getPgRentDetailsById(int id) {

        PgRentDto pgRentDto = null;

        String sql = "SELECT * FROM pg_rent_details WHERE id = ? AND isActive = 1";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, username, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                preparedStatement.setInt(1, id);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {

                    if (resultSet.next()) {
                        pgRentDto = new PgRentDto();

                        pgRentDto.setPgName(resultSet.getString("pgName"));
                        pgRentDto.setOwnerName(resultSet.getString("ownerName"));
                        pgRentDto.setLocation(resultSet.getString("location"));
                        pgRentDto.setMonthlyRent(resultSet.getDouble("monthlyRent"));
                        pgRentDto.setSharingType(resultSet.getString("sharingType"));
                        pgRentDto.setAvailableRooms(resultSet.getInt("availableRooms"));
                        pgRentDto.setFoodAvailable(resultSet.getBoolean("foodAvailable"));
                        pgRentDto.setTenantName(resultSet.getString("tenantName"));
                        pgRentDto.setAdvanceAmount(resultSet.getDouble("advanceAmount"));
                        pgRentDto.setPaymentStatus(resultSet.getString("paymentStatus"));
                        pgRentDto.setPaymentMode(resultSet.getString("paymentMode"));
                    }
                }
            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

        return pgRentDto;
    }


    @Override
    public List<PgRentDto> getAllPgRentDetails() {

        List<PgRentDto> pgRentList = new ArrayList<>();

        String sql = "SELECT * FROM pg_rent_details WHERE isActive = 1";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, username, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(sql);
                 ResultSet resultSet = preparedStatement.executeQuery()) {

                while (resultSet.next()) {

                    PgRentDto pgRentDto = new PgRentDto();

                    pgRentDto.setPgName(resultSet.getString("pgName"));
                    pgRentDto.setOwnerName(resultSet.getString("ownerName"));
                    pgRentDto.setLocation(resultSet.getString("location"));
                    pgRentDto.setMonthlyRent(resultSet.getDouble("monthlyRent"));
                    pgRentDto.setSharingType(resultSet.getString("sharingType"));
                    pgRentDto.setAvailableRooms(resultSet.getInt("availableRooms"));
                    pgRentDto.setFoodAvailable(resultSet.getBoolean("foodAvailable"));
                    pgRentDto.setTenantName(resultSet.getString("tenantName"));
                    pgRentDto.setAdvanceAmount(resultSet.getDouble("advanceAmount"));
                    pgRentDto.setPaymentStatus(resultSet.getString("paymentStatus"));
                    pgRentDto.setPaymentMode(resultSet.getString("paymentMode"));

                    pgRentList.add(pgRentDto);
                }
            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

        return pgRentList;
    }


    @Override
    public List<String> getLocationbyPgname(String pgName) {

        List<String> listDto = new ArrayList<>();

        String sql = "SELECT location FROM pg_rent_details WHERE pgName = ? AND isActive = 1";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, username, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                preparedStatement.setString(1, pgName);

                try (ResultSet resultSet = preparedStatement.executeQuery()) {

                    while (resultSet.next()) {

                        String location = resultSet.getString("location");

                        listDto.add(location);
                    }
                }

            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

        return listDto;
    }



    // UPDATE RENT
        @Override
        public int updateRentById ( double monthlyRent, int id){

            int result = 0;

            String sql = "UPDATE pg_rent_details SET monthlyRent = ? " +
                    "WHERE id = ? AND isActive = 1";

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");

                try (Connection connection = DriverManager.getConnection(url, username, password);
                     PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                    preparedStatement.setDouble(1, monthlyRent);
                    preparedStatement.setInt(2, id);

                    result = preparedStatement.executeUpdate();
                }

            } catch (ClassNotFoundException | SQLException e) {
                throw new RuntimeException(e);
            }

            return result;
        }

        // SOFT DELETE
        @Override
        public int deletePgRentById ( int id){

            int result = 0;

            String sql = "UPDATE pg_rent_details SET isActive = 0 " +
                    "WHERE id = ? AND isActive = 1";

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");

                try (Connection connection = DriverManager.getConnection(url, username, password);
                     PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                    preparedStatement.setInt(1, id);

                    result = preparedStatement.executeUpdate();
                }

            } catch (ClassNotFoundException | SQLException e) {
                throw new RuntimeException(e);
            }

            return result;
        }

        @Override
        public boolean checkPgName (String pgName){

            String sql = "select exists(select 1 from pg_rent_details where pgName= ? and isActive =1)as pgName_present";

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");


                try (Connection connection = DriverManager.getConnection(url, username, password);
                     PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                    preparedStatement.setString(1, pgName);

                    try (ResultSet resultSet = preparedStatement.executeQuery()) {

                        if (resultSet.next()) {
                            return resultSet.getBoolean("pgName_present");
                        }

                    }
                }
            } catch (ClassNotFoundException | SQLException e) {
                throw new RuntimeException(e);
            }
            return false;
        }

    }
