package com.xworkz.jdbc.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor

public class Dto {

    private int id;
    private String name;
    private double price;
    private String address;
    private int age;
}
