package com.xworkz.movies.dto;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class NetflixDto {

    private int id;
    private String username;
    private String email;
    private String password;
    private String movieName;
    private double ratings;
    private int releaseYear;

}
