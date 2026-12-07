package com.xworkz.show.dao;

import com.xworkz.show.dto.UserDto;

import java.util.List;

public interface UsersDao {

    public String saveUserInfo(UserDto userDto);


    List<UserDto> readUserDetails();


    String getUserNamebyemailId(String email);

    String getPasswordbyEmailId(String email);

    String getGenderbyUserName(String userName);

    long getPhonebyUserId(int userId);


    String[] getNameAndEmailById(int userId);

    Object[] getUserNameAndPhoneByEmail(String email);
}
