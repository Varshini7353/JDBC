package com.xworkz.showroom.showroomcontroller;

import com.xworkz.showroom.showroomdto.ShowroomDto;
import com.xworkz.showroom.showroomservice.ShowroomService;
import com.xworkz.showroom.showroomservice.ShowroomServiceImpl;

import java.util.List;

public class ShowroomController {

    ShowroomService showroomService = new ShowroomServiceImpl();

    public String saveShowroomInfo(ShowroomDto showroomDto){
        return showroomService.saveShowroomInfo(showroomDto);
    }

    public List<ShowroomDto> readShowroomDetails(){
        return showroomService.readShowroomDetails();
    }

    public String updateOwnerNameByShowroomId(String ownerName ,int showroomId){
        return showroomService.updateOwnerNameByShowroomId(ownerName,showroomId);
    }

    public String deleteRegistrationNumberByShowroomId(int showroomId){
        return showroomService.deleteRegistrationNumberByShowroomId(showroomId);
    }
}
