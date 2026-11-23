package com.xworkz.songs.dto;

public class SpotifyDto {

    private int id;
    private String songName;
    private int volume;
    private double duration;


    public void setId(int id){
        this.id=id;
    }

    public int getId(){
        return id;
    }

    public void setSongName(String songName){
        this.songName=songName;
    }

    public String getSongName(){
        return songName;
    }

    public void setVolume(int volume){
        this.volume=volume;
    }

    public int getVolume(){
        return volume;
    }

    public void setDuration(double duration){
        this.duration=duration;
    }

    public double getDuration(){
        return duration;
    }
}
