
package com.xworkz.pg;

import com.xworkz.pg.pgrentDao.PgRentDaoImpl;
import com.xworkz.pg.pgrentdto.PgRentDto;
import com.xworkz.pg.service.PgRentServiceImpl;
import com.xworkz.pg.usercontroller.PgRentController;

import java.util.List;

public class Runner {

    public static void main(String[] args) {

        PgRentController pgRentController = new PgRentController();
        PgRentDto pgRentDto = new PgRentDto();
        pgRentDto.setPgName("Golden pg");
        pgRentDto.setOwnerName("Rahul");
        pgRentDto.setLocation("Rajajinagar");
        pgRentDto.setMonthlyRent(5500.00);
        pgRentDto.setSharingType("Six sharing");
        pgRentDto.setAvailableRooms(10);
        pgRentDto.setFoodAvailable(true);
        pgRentDto.setTenantName("Harish");
        pgRentDto.setAdvanceAmount(3000.00);
        pgRentDto.setPaymentStatus("Paid");
        pgRentDto.setPaymentMode("Online");



//        String saveResult = pgRentController.savePgRentDetails(pgRentDto);
//        System.out.println(saveResult);
//
//
    //      PgRentDto pgDetails = pgRentController.getPgRentDetailsById(1);
//        System.out.println("PG Details: " + pgDetails);
//
//
//        List<PgRentDto> pgRentList = pgRentController.getAllPgRentDetails();
//        for (PgRentDto details : pgRentList) {
//            System.out.println(details);
//        }
//
//        String updateResult = pgRentController.updateRentById(9500.00, 1);
//        System.out.println(updateResult);
//
//        String deleteResult =pgRentController.deletePgRentById(1);
//        System.out.println(deleteResult);

        boolean result = pgRentController.checkPgName("Golden PG");
        System.out.println(result);

        List<String>  results = pgRentController.getLocationbyPgname("Sri Sai PG");
        System.out.println(results);
    }
}
