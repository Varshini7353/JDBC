package com.xworkz.show.service;

import com.xworkz.show.dao.MovieDao;
import com.xworkz.show.dao.MoviesDao;
import com.xworkz.show.dto.MovieDto;

import java.util.List;

public class MovieService implements MovieServices {

    MoviesDao dao = new MovieDao();

    @Override
    public String saveMovieInfo(MovieDto movieDto) {

        System.out.println("MovieService layer");
      //  System.out.println(movieDto.getRatings());


        return dao.saveMoviesInfo(movieDto);


    }

    @Override
    public List<MovieDto> readMovieDetails() {
        dao.readMovieDetails();

        return dao.readMovieDetails();
    }


}

