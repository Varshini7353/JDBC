package com.xworkz.products.service;

import com.xworkz.products.dao.DaoImpl;
import com.xworkz.products.dao.ProductDao;
import com.xworkz.products.dto.ProductDto;

public class Serviceimpl implements ProductService{
    @Override
    public void saveProductInfo(ProductDto dto) {

        System.out.println("Now we are in service");
        System.out.println(dto.getId());

        ProductDao dao = new DaoImpl();
        dao.saveProductInfo(dto);

    }
}
