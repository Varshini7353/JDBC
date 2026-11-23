package com.xworkz.jdbc.service;

import com.xworkz.jdbc.dao.Dao;
import com.xworkz.jdbc.dao.DaoImpl;
import com.xworkz.jdbc.dto.Dto;

public class ServiceImpl implements Service{


    @Override
    public void saveDetails(Dto dto) {

        System.out.println(dto.getName());

        Dao dao =  new DaoImpl();
        dao.saveDetails(dto);

    }
}
