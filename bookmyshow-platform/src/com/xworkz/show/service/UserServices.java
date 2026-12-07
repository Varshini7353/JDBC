package com.xworkz.show.service;

import com.xworkz.show.dto.UserDto;

import java.util.List;

public interface UserServices {

    public String saveUserInfo(UserDto userDto);

    List<UserDto> readUserDetails();

    public String getUserNamebyemailId(String email);

    public String getPasswordbyEmailId(String email);

    public String getGenderbyUserName(String userName) ;

    public long getPhonebyUserId(int userId) ;

    public String[] getNameAndEmailById(int userId);

    public  Object[] getUserNameAndPhoneByEmail(String email);
}
