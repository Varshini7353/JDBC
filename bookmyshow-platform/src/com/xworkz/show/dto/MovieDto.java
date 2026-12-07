package com.xworkz.show.dto;

import lombok.*;


@Setter
@ToString
@Getter
@AllArgsConstructor
@NoArgsConstructor

public class MovieDto {

    private int movieId;
    private String movieName;
    private double ratings;
    private double price;
    private String language;
    private String directorName;
}
