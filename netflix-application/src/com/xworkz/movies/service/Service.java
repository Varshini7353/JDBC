package com.xworkz.movies.service;

import com.xworkz.movies.dto.NetflixDto;

import java.util.List;

public interface Service {

    public String saveMovies(NetflixDto netflixDto);

    public List<NetflixDto> readDetails();


}
