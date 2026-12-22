package com.xworkz.showroom.showroomservice;

import com.xworkz.showroom.showroomdto.ShowroomDto;

import java.util.List;

public interface ShowroomService {

    public String saveShowroomInfo(ShowroomDto showroomDto);

    List<ShowroomDto> readShowroomDetails();


    String updateOwnerNameByShowroomId(String ownerName, int showroomId);

   String deleteRegistrationNumberByShowroomId(int showroomId);
}
