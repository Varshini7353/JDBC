package com.xworkz.show.controlleer;

import com.xworkz.show.dto.UserDto;
import com.xworkz.show.service.UserService;
import com.xworkz.show.service.UserServices;

import java.util.List;

public class UserController {


    UserServices services = new UserService();

    public String saveUserInfo(UserDto userDto) {
        System.out.println("UserController");
        return services.saveUserInfo(userDto);
    }

    public List<UserDto> readUserDetails() {
        return services.readUserDetails();
    }


    public String getUserNamebyemailId(String email) {
        return services.getUserNamebyemailId(email);
    }

    public String getPasswordbyEmailId(String email) {
        return services.getPasswordbyEmailId(email);
    }

    public String getGenderbyUserName(String userName) {
        return services.getGenderbyUserName(userName);
    }

    public long getPhonebyUserId(int userId) {
        return services.getPhonebyUserId(userId);
    }

    public String[] getNameAndEmailById(int userId) {
        return services.getNameAndEmailById(userId);
    }

    public Object[] getUserNameAndPhoneByEmail(String email) {
        System.out.println("controller");
        return services.getUserNameAndPhoneByEmail(email);
    }
}
