package com.xworkz.show.dao;

import com.xworkz.show.dto.MovieDto;

import java.util.List;

public interface MoviesDao {

    public String saveMoviesInfo(MovieDto movieDto);

    List<MovieDto> readMovieDetails();


}
