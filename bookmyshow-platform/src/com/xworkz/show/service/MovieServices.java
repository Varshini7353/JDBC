package com.xworkz.show.service;

import com.xworkz.show.dto.MovieDto;

import java.util.List;

public interface MovieServices {

    public String saveMovieInfo(MovieDto movieDto);

    public List<MovieDto> readMovieDetails();


}