package com.xworkz.products.controller;

import com.xworkz.products.dto.ProductDto;
import com.xworkz.products.service.ProductService;
import com.xworkz.products.service.Serviceimpl;

public class ProductController {

    public void saveProductInfo(ProductDto dto){

        System.out.println("Product info saved successfully");

        System.out.println(dto.getId());
        System.out.println(dto.getProductGrade());

        ProductService service =  new Serviceimpl();
        service.saveProductInfo(dto);



    }
}
