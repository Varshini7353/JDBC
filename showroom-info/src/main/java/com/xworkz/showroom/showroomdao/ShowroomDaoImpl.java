package com.xworkz.showroom.showroomdao;

import com.xworkz.showroom.showroomdto.ShowroomDto;
import org.hibernate.cfg.Configuration;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ShowroomDaoImpl  implements ShowroomDao {

    String url = "jdbc:mysql://localhost:3306/showroom_db";
    String username = "root";
    String password = "1234";

    @Override
    public int saveShowroomInfo(ShowroomDto showroomDto) {

        int result = 0;
        String sql = "insert into showroom_details(id, showRoomName, ownerName, location,city,phoneNumber,noOfEmployees,registrationNumber,openingTime,closingTime) values (?,?,?,?,?,?,?,?,?,?)";

        Configuration configuration = new Configuration();
        configuration.configure();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, username, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                System.out.println("Data saved successfully");
                preparedStatement.setInt(1, showroomDto.getShowroomId());
                preparedStatement.setString(2, showroomDto.getShowRoomName());
                preparedStatement.setString(3, showroomDto.getOwnerName());
                preparedStatement.setString(4, showroomDto.getLocation());
                preparedStatement.setString(5, showroomDto.getCity());
                preparedStatement.setLong(6, showroomDto.getPhoneNumber());
                preparedStatement.setInt(7, showroomDto.getNoOfEmployees());
                preparedStatement.setString(8, showroomDto.getRegistrationNumber());
                preparedStatement.setString(9, showroomDto.getOpeningTime());
                preparedStatement.setString(10, showroomDto.getClosingTime());

                result = preparedStatement.executeUpdate();

            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }


        return result;
    }

    @Override
    public List<ShowroomDto> readShowroomDetails() {

        List<ShowroomDto> showroomDtoList = new ArrayList<>();

        String sql = "select * from showroom_details ";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, username, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(sql);
                 ResultSet resultSet = preparedStatement.executeQuery()) {

                while (resultSet.next()) {

                    ShowroomDto showroomDto = new ShowroomDto();

                    showroomDto.setShowroomId(resultSet.getInt(1));
                    showroomDto.setShowRoomName(resultSet.getString(2));
                    showroomDto.setOwnerName(resultSet.getString(3));
                    showroomDto.setLocation(resultSet.getString(4));
                    showroomDto.setCity(resultSet.getString(5));
                    showroomDto.setPhoneNumber(resultSet.getLong(6));
                    showroomDto.setNoOfEmployees(resultSet.getInt(7));
                    showroomDto.setRegistrationNumber(resultSet.getString(8));
                    showroomDto.setOpeningTime(resultSet.getString(9));
                    showroomDto.setClosingTime(resultSet.getString(10));

                    showroomDtoList.add(showroomDto);

                }
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }


        return showroomDtoList;
    }

    @Override
    public int updateOwnerNameByShowroomId(String ownerName,int showroomId) {

        int result = 0;
        String sql = "update showroom_details set ownerName =? where id=?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, username, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                preparedStatement.setString(1,ownerName);
                preparedStatement.setInt(2,showroomId);

                result = preparedStatement.executeUpdate();

            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    @Override
    public int deleteRegistrationNumberByShowroomId(int showroomId) {

        int result = 0;
        String sql = "delete from showroom_details where id=?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection connection = DriverManager.getConnection(url, username, password);
                 PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                preparedStatement.setInt(1, showroomId);

                result = preparedStatement.executeUpdate();

            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }
}
