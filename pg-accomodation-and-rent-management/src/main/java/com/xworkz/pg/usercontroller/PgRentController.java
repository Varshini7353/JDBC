
package com.xworkz.pg.usercontroller;

import com.xworkz.pg.pgrentdto.PgRentDto;
import com.xworkz.pg.service.PgRentService;
import com.xworkz.pg.service.PgRentServiceImpl;

import java.util.List;

public class PgRentController {

    PgRentService pgRentService =  new PgRentServiceImpl();

    public String savePgRentDetails(PgRentDto pgRentDto) {
        return pgRentService.savePgRentDetails(pgRentDto);
    }

    public PgRentDto getPgRentDetailsById(int id) {
        return pgRentService.getPgRentDetailsById(id);

    }
    public  List<String> getLocationbyPgname(String pgName) {
        return pgRentService.getLocationbyPgname(pgName);
    }

    public List<PgRentDto> getAllPgRentDetails() {
        return pgRentService.getAllPgRentDetails();
    }

    public String updateRentById(double monthlyRent, int id) {
        return pgRentService.updateRentById(monthlyRent, id);
    }

    public String deletePgRentById(int id) {
        return pgRentService.deletePgRentById(id);
    }

    public boolean checkPgName(String pgName){
        return pgRentService.checkPgName(pgName);



        }
    }

