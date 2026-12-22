package com.xworkz.showroom.showroomdao;

import com.xworkz.showroom.showroomdto.ShowroomDto;

import java.util.ArrayList;
import java.util.List;

public interface ShowroomDao {

    public int saveShowroomInfo(ShowroomDto showroomDto);

    List<ShowroomDto> readShowroomDetails();

    int updateOwnerNameByShowroomId(String ownerName ,int showroomId);

    int deleteRegistrationNumberByShowroomId(int showroomId);
}
