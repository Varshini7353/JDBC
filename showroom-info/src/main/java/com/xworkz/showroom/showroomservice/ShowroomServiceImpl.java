package com.xworkz.showroom.showroomservice;

import com.xworkz.showroom.showroomdao.ShowroomDao;
import com.xworkz.showroom.showroomdao.ShowroomDaoImpl;
import com.xworkz.showroom.showroomdto.ShowroomDto;

import java.util.List;

public class ShowroomServiceImpl implements ShowroomService{

    ShowroomDao showroomDao = new ShowroomDaoImpl();

    @Override
    public String saveShowroomInfo(ShowroomDto showroomDto) {
        if(showroomDto == null){
            return  "Showroom details could not br null";
        }
        int result = showroomDao.saveShowroomInfo(showroomDto);

        if(result>0){
            return  "Showroom details saved successfully";
        }else
            return "Showroom details not saved";
    }

    @Override
    public List<ShowroomDto> readShowroomDetails() {
        return showroomDao.readShowroomDetails();
    }


    @Override
    public String updateOwnerNameByShowroomId(String ownerName, int showroomId) {

        if(showroomId<0) {
            return "Invalid showroomId";
        }

        int result = showroomDao.updateOwnerNameByShowroomId(ownerName,showroomId);

        if(result>0) {
            return "Data updated successfully for showroomId:" + showroomId;
        }else
            return "Data not updated for id:"+showroomId;
    }

    @Override
    public String  deleteRegistrationNumberByShowroomId(int showroomId) {

        int result =  showroomDao.deleteRegistrationNumberByShowroomId(showroomId);

        if(result>0){
            return "RegistrationNumber deleted for ShowroomId:"+showroomId;
        }else
            return "RegistrationNumber not deleted for ShowroomId:"+showroomId;

    }
}
