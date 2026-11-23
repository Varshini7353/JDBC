package com.xworkz.songs.controller;

import com.xworkz.songs.dto.SpotifyDto;

public class SpotifyController {

    public static void saveData(SpotifyDto dto){

        System.out.println("Data saved succesfully");

        System.out.println(dto.getSongName());




    }
}
