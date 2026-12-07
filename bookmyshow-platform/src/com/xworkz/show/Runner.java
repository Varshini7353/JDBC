package com.xworkz.show;

import com.xworkz.show.controller.MovieController;
import com.xworkz.show.controlleer.UserController;
import com.xworkz.show.dto.MovieDto;
import com.xworkz.show.dto.UserDto;

import java.util.List;

public class Runner {

    public static void main(String[] args) {

//        MovieController controller = new MovieController();
//        MovieDto movieDto = new MovieDto();
//        movieDto.setMovieId(12);
//        movieDto.setMovieName("OsdsdsM");
//        movieDto.setRatings(4.5);
//        movieDto.setPrice(230.00);
//        movieDto.setLanguage("Kannada");
//        movieDto.setDirectorName("Rahul");
//
//
//        String result =controller.saveMoviesInfo(movieDto);
//        System.out.println(result);
//
//
//
//        List<MovieDto> movieDtoList=controller.readMovieDetails();
//        System.out.println(movieDtoList.get(0));
//        System.out.println(movieDtoList.get(1));
//        System.out.println(movieDtoList.get(2));
//        System.out.println(movieDtoList.get(3));
//        System.out.println(movieDtoList.get(4));
//        System.out.println(movieDtoList.get(5));
//        System.out.println(movieDtoList.get(6));


        System.out.println("--------------------------------------------------");
        UserController controller1 = new UserController();
        UserDto userDto = new UserDto();
        userDto.setUserId(107);
        userDto.setUserName("Daksha");
        userDto.setEmail("vars@gmail.com");
        userDto.setPassword("1223");
        userDto.setGender("Female");
        userDto.setPhone(76508754L);
        userDto.setAge(21);

        String result1 = controller1.saveUserInfo(userDto);
        System.out.println(result1);


//        List<UserDto>userDtoList =controller1.readUserDetails();
//
//        System.out.println(userDtoList.get(0));
//        System.out.println(userDtoList.get(1));
//        System.out.println(userDtoList.get(2));
//        System.out.println(userDtoList.get(3));
//        System.out.println(userDtoList.get(4));
//        System.out.println(userDtoList.get(5));
//        System.out.println(userDtoList.get(6));

//        String username = controller1.getUserNamebyemailId("varsha@gmail.com");
//
//        System.out.println("Username: " + username);
//
//
//        String userPassword = controller1.getPasswordbyEmailId("varshax@gmail.com");
//        System.out.println("Password:"+userPassword);
//
//        String gender = controller1.getGenderbyUserName("varshini");
//        System.out.println("gender:"+gender);

//        long phone = controller1.getPhonebyUserId(101);
//        System.out.println("Phone:"+phone);
//
//        System.out.println("----------------------------------------------");

        String[] userDetails = controller1.getNameAndEmailById(103);

        System.out.println("UserName:" + userDetails[0]);
        System.out.println("EmailId:" + userDetails[1]);

        System.out.println("----------------------------------------------");

        Object[] userInfo = controller1.getUserNameAndPhoneByEmail("vars@gmail.com");
        for (Object users : userInfo) {
            System.out.println(users);


//        System.out.println("Username:"+userInfo[0]);
//        System.out.println("Phone:"+userInfo[1]);
        }


    }
}

