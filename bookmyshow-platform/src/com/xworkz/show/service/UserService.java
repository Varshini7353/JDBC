package com.xworkz.show.service;

import com.xworkz.show.dao.UserDao;
import com.xworkz.show.dao.UsersDao;
import com.xworkz.show.dto.UserDto;

import java.util.List;

public class UserService implements UserServices{

    UsersDao dao = new UserDao();

    @Override
    public String saveUserInfo(UserDto userDto) {
        System.out.println("UserService");
       // System.out.println(userDto.getEmail());


        return dao.saveUserInfo(userDto);


    }

    @Override
    public List<UserDto> readUserDetails() {
        return dao.readUserDetails();
    }

    @Override
    public String getUserNamebyemailId(String email) {
        return dao.getUserNamebyemailId(email);

    }

    @Override
    public String getPasswordbyEmailId(String email) {
        return dao.getPasswordbyEmailId(email);
    }

    @Override
    public String getGenderbyUserName(String userName) {
        return dao.getGenderbyUserName(userName);
    }

    @Override
    public long getPhonebyUserId(int userId) {
        return dao.getPhonebyUserId(userId);
    }

    @Override
    public String[] getNameAndEmailById(int userId) {
        return dao.getNameAndEmailById(userId);
    }

    @Override
    public Object[] getUserNameAndPhoneByEmail(String email) {

        System.out.println("service");
        if (email!=null && !email.isEmpty()) {
            System.out.println("valid email");


        Object[] result = dao.getUserNameAndPhoneByEmail(email);
        if (result[0] != null && result[1] != null) {
            System.out.println(" data retrieved successfully");
        }
        return result;
    }else{
        System.out.println("Invalid email ");

    }
    return new Object[2];
}
}
