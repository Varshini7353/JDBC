package com.xworkz.products.dto;

import lombok.*;


@Setter
@Getter
@NoArgsConstructor
@ToString


public class ProductDto {

    private int id;
    private byte quantity;
    private float discount;
    private double price;
    private boolean discountAvailable;
    private long phone;
    private char productGrade;
    private short productRating;
}
