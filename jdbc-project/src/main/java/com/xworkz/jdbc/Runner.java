package com.xworkz.jdbc;

import com.xworkz.jdbc.controller.Controller;
import com.xworkz.jdbc.dto.Dto;

public class Runner {


    public static void main(String[] args) {

        Controller controller =  new Controller();

        Dto dto = new Dto();
        dto.setId(1);
        dto.setName("Varsha");
        dto.setPrice(2000.00);
        dto.setAddress("Madhugiri");
        dto.setAge(21);

        controller.saveDetails(dto);



    }
}
