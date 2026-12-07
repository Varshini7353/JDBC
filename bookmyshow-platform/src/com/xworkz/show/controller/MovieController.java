package com.xworkz.show.controller;

import com.xworkz.show.dto.MovieDto;
import com.xworkz.show.service.MovieService;
import com.xworkz.show.service.MovieServices;

import java.util.List;

public class MovieController {

    MovieServices service = new MovieService();
    public String saveMoviesInfo(MovieDto movieDto) {
        System.out.println("Moviecontroller layer");
       // System.out.println(movieDto.getMovieName());


        return service.saveMovieInfo(movieDto);
    }

        public List<MovieDto> readMovieDetails(){
            return service.readMovieDetails();

    }

    }

