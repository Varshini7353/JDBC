package com.xworkz.show.dao;

import com.xworkz.show.dto.UserDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDao implements UsersDao {

    String url = "jdbc:mysql://localhost:3306/users_db";
    String username = "root";
    String password = "1234";

    @Override
    public String saveUserInfo(UserDto userDto) {
        System.out.println("dao layer");
        //System.out.println(userDto.getPhone());


        Connection connection = null;
        Statement statement = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, username, password);

            System.out.println("user data saved successfully");
            statement = connection.createStatement();
            String sql = "insert into users_data(userId,userName,email,password,gender,phone ,age)values(" + userDto.getUserId() + ",'" + userDto.getUserName() + "','" + userDto.getEmail() + "','" + userDto.getPassword() + "','" + userDto.getGender() + "'," + userDto.getPhone() + "," + userDto.getAge() + ")";
            int result = statement.executeUpdate(sql);
            System.out.println(result);

            return "users saved successfully";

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

    }


    @Override
    public List<UserDto> readUserDetails() {

        List<UserDto> userDtoList = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(url, username, password);

            Statement statement = connection.createStatement();

            String sql = "select * from users_data";

            ResultSet row = statement.executeQuery(sql);

            while (row.next()) {

                UserDto userDto = new UserDto();

                userDto.setUserId(row.getInt(1));
                userDto.setUserName(row.getString(2));
                userDto.setEmail(row.getString(3));
                userDto.setPassword(row.getString(4));
                userDto.setGender(row.getString(5));
                userDto.setPhone(row.getLong(6));
                userDto.setAge(row.getInt(7));


                userDtoList.add(userDto);
            }

            return userDtoList;

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public String getUserNamebyemailId(String email) {

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        String userName = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, username, password);

            System.out.println("Connection build successfully");
            statement = connection.createStatement();

            String sql = "select userName from users_data where email = '" + email + "'";
            resultSet = statement.executeQuery(sql);

            if (resultSet.next()) {
                userName = resultSet.getString("userName");
            }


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
                if (resultSet != null) {
                    resultSet.close();
                }
                System.out.println("Connection and statement closed");
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        }
        return userName;
    }

    @Override
    public String getPasswordbyEmailId(String email) {

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        String userPassword = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(url, username, password);

            System.out.println("Connection build successfully");

            statement = connection.createStatement();

            String sql = "select password from users_data where email = '" + email + "'";

            resultSet = statement.executeQuery(sql);

            if (resultSet.next()) {
                userPassword = resultSet.getString("password");
            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);

        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (statement != null) {
                    statement.close();
                }
                if (connection != null) {
                    connection.close();
                }

                System.out.println("Connection and statement closed");

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        return userPassword;
    }

    @Override
    public String getGenderbyUserName(String userName) {

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        String gender = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(url, username, password);

            System.out.println("Connection build successfully");

            statement = connection.createStatement();

            String sql = "select gender from users_data where userName = '" + userName + "'";

            resultSet = statement.executeQuery(sql);

            if (resultSet.next()) {
                gender = resultSet.getString("gender");
            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);

        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (statement != null) {
                    statement.close();
                }
                if (connection != null) {
                    connection.close();
                }

                System.out.println("Connection and statement closed");

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        return gender;
    }

    @Override
    public long getPhonebyUserId(int userId) {
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        long phone = 0;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, username, password);

            statement = connection.createStatement();

            String sql = "select phone from users_data where userId = " + userId;

            resultSet = statement.executeQuery(sql);

            if (resultSet.next()) {
                phone = resultSet.getLong("phone");
            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        return phone;
    }

    @Override
    public String[] getNameAndEmailById(int userId) {

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        String userName = null;
        String email = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, username, password);

            statement = connection.createStatement();

            String sql = "select userName, email from users_data where userId = " + userId;

            resultSet = statement.executeQuery(sql);

            if (resultSet.next()) {
                userName = resultSet.getString("userName");
                email = resultSet.getString("email");
            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        return new String[]{userName, email};
    }


    @Override
    public Object[] getUserNameAndPhoneByEmail(String email) {

        System.out.println("dao");
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        String sql = null;

//        String userName = null;
//        long phone = 0;
        Object[] object = new Object[2];

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, username, password);

            statement = connection.createStatement();
            sql = "select userName, phone from users_data where email = '" + email+"'";


            resultSet = statement.executeQuery(sql);

            if (resultSet.next()) {
                object[0] = resultSet.getString("userName");
                object[1] = resultSet.getLong("phone");
            }


        } catch (ClassNotFoundException | SQLException e) {
           // System.out.println("data  basee error"+e.getMessage());
            throw new RuntimeException(e);
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }


        }
        return object;
    }
}