package com.xworkz.jdbc.controller;

import com.xworkz.jdbc.dto.Dto;
import com.xworkz.jdbc.service.Service;
import com.xworkz.jdbc.service.ServiceImpl;

public class Controller {

    public void saveDetails(Dto dto){

        System.out.println("now in controller layer");

        System.out.println(dto.getName());

        Service service = new ServiceImpl();
        service.saveDetails(dto);
    }
}
