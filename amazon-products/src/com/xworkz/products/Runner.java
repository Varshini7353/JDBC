package com.xworkz.products;

import com.xworkz.products.controller.ProductController;
import com.xworkz.products.dto.ProductDto;

public class Runner {

    public static void main(String[] args) {


        ProductController controller = new ProductController();

        ProductDto dto = new ProductDto();
        dto.setId(3);
        dto.setQuantity((byte)12);
        dto.setDiscount(6.9f);
        dto.setPrice(400.00);
        dto.setDiscountAvailable(true);
        dto.setPhone(18876546);
        dto.setProductGrade('B');
        dto.setProductRating((short) 9);

        controller.saveProductInfo(dto);


    }
}
