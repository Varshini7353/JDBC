package com.xworkz.show.dto;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class UserDto {

    private int userId;
    private String userName;
    private String email;
    private String password;
    private String gender;
    private long phone;
    private int age;


}
