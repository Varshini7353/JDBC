package com.xworkz.movies.service;

import com.xworkz.movies.dao.NetflixDao;
import com.xworkz.movies.dao.NetflixDaoImpl;
import com.xworkz.movies.dto.NetflixDto;

import java.util.List;

public class NetflixServiceImpl implements Service {

    NetflixDao dao = new NetflixDaoImpl();

    @Override
    public String saveMovies(NetflixDto netflixDto) {
        System.out.println("Service layer");

        System.out.println(netflixDto.getId());

        dao.saveMovies(netflixDto);
        return "Movies saved successfully at service";
    }

    @Override
    public List<NetflixDto> readDetails() {
        dao.readDetails();
        return dao.readDetails();
    }


}
