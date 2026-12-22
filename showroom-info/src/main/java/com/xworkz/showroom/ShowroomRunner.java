package com.xworkz.showroom;

import com.xworkz.showroom.showroomcontroller.ShowroomController;
import com.xworkz.showroom.showroomdto.ShowroomDto;

import java.util.List;

public class ShowroomRunner {

    public static void main(String[] args) {

        ShowroomController showroomController = new ShowroomController();

        ShowroomDto showroomDto = new ShowroomDto();
        showroomDto.setShowroomId(109);
        showroomDto.setShowRoomName("Thar");
        showroomDto.setOwnerName("Harshitha");
        showroomDto.setLocation(" Mysore");
        showroomDto.setCity("Mysore");
        showroomDto.setPhoneNumber(592178987);
        showroomDto.setNoOfEmployees(50);
        showroomDto.setRegistrationNumber("612121FGH");
        showroomDto.setOpeningTime("6-00-00 AM");
        showroomDto.setClosingTime("11-00-00 PM");

        String result  = showroomController.saveShowroomInfo(showroomDto);
        System.out.println(result);


//        List<ShowroomDto> showroomDtoList = showroomController.readShowroomDetails();
//        for (ShowroomDto showroomDto1 : showroomDtoList){
//            System.out.println(showroomDto1);
//        }

        String result1 =  showroomController.updateOwnerNameByShowroomId("Harish",103);
        System.out.println(result1);

        String result2  = showroomController.deleteRegistrationNumberByShowroomId(105);
        System.out.println(result2);
    }
}
