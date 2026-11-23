package com.xworkz.songs;

import com.xworkz.songs.controller.SpotifyController;
import com.xworkz.songs.dto.SpotifyDto;

public class Runner {

    public static void main(String[] args) {

        SpotifyController controller =  new SpotifyController();

        SpotifyDto dto = new SpotifyDto();
        dto.setId(1);
        dto.setSongName("Perfect");
        dto.setVolume(5);
        dto.setDuration(4.23);


    }



}
