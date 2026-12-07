package com.xworkz.movies.dao;

import com.xworkz.movies.dto.NetflixDto;

import java.util.List;

public interface NetflixDao {

    public String saveMovies(NetflixDto netflixDto);

    List<NetflixDto> readDetails();

}
