package com.xworkz.movies;

import com.xworkz.movies.controller.Controller;
import com.xworkz.movies.dto.NetflixDto;

import java.util.List;

public class NetflixRunner {

    public static void main(String[] args) {

        Controller controller = new Controller();

        NetflixDto netflixDto = new NetflixDto();
        netflixDto.setId(3);
        netflixDto.setUsername("Varsha");
        netflixDto.setEmail("varsha@gmail.com");
        netflixDto.setPassword("Varsha@123");
        netflixDto.setMovieName("DC");
        netflixDto.setRatings(4.5);
        netflixDto.setReleaseYear(2027);


        controller.saveMovies(netflixDto);
        List<NetflixDto> netflixDtoList= controller.readDetails();
        System.out.println(netflixDtoList.get(0));
        System.out.println(netflixDtoList.get(1));
        System.out.println(netflixDtoList.get(2));
        System.out.println(netflixDtoList.get(3));
        System.out.println(netflixDtoList.get(4));
        System.out.println(netflixDtoList.get(5));
        System.out.println(netflixDtoList.get(6));
       // System.out.println(netflixDtoList.get(7));
        //System.out.println(netflixDtoList.get(8));

       /* for(NetflixDto ref : netflixDtoList ){
            System.out.println(ref);
        }
        System.out.println("Total records: " + netflixDtoList.size());*/



    }
}
