package com.xworkz.movies.controller;

import com.xworkz.movies.dto.NetflixDto;
import com.xworkz.movies.service.NetflixServiceImpl;
import com.xworkz.movies.service.Service;

import java.util.List;

public class Controller {

    Service service = new NetflixServiceImpl();

    public  String saveMovies(NetflixDto netflixDto){
        System.out.println("Controller layer");

        System.out.println(netflixDto.getId());
        service.saveMovies(netflixDto);

        return "Movies saved in controller";
    }
    public List<NetflixDto> readDetails(){
        service.readDetails();

        return service.readDetails();
    }


}
