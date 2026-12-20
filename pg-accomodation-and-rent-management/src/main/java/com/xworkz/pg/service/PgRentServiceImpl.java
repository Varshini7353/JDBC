
package com.xworkz.pg.service;

import com.xworkz.pg.pgrentDao.PgRentDao;
import com.xworkz.pg.pgrentDao.PgRentDaoImpl;
import com.xworkz.pg.pgrentdto.PgRentDto;

import java.util.List;

public class PgRentServiceImpl implements PgRentService {


    PgRentDao pgRentDao = new PgRentDaoImpl();

    @Override
    public String savePgRentDetails(PgRentDto pgRentDto) {


        if (pgRentDto == null) {
            return "PG rent details cannot be null";
        }

        int result1 = pgRentDao.savePgRentDetails(pgRentDto);

        if (result1 > 0) {
            return "PG rent details saved successfully";
        }
        return "PG rent details not saved";
    }

    @Override
    public PgRentDto getPgRentDetailsById(int id) {

        if (id <= 0) {
            return null;
        }
        return pgRentDao.getPgRentDetailsById(id);
    }

    @Override
    public List<PgRentDto> getAllPgRentDetails() {

        return pgRentDao.getAllPgRentDetails();
    }

    @Override
    public List<String> getLocationbyPgname(String pgName) {
        if(pgName == null){

        }
        return pgRentDao.getLocationbyPgname(pgName);
    }

    @Override
    public String updateRentById(double monthlyRent, int id) {

        if (monthlyRent <= 0 || id <= 0) {
            return "Invalid rent amount or ID";
        }

        int result = pgRentDao.updateRentById(monthlyRent, id);

        if (result > 0) {
            return "Rent updated successfully";
        }

        return "Rent not updated";
    }

    @Override
    public String deletePgRentById(int id) {

        if (id <= 0) {
            return "Invalid ID";
        }

        int result = pgRentDao.deletePgRentById(id);

        if (result > 0) {
            return "PG rent details deleted successfully";
        }

        return "PG rent details not deleted";
    }

    @Override
    public boolean checkPgName(String pgName) {
        return pgRentDao.checkPgName(pgName);
    }


}
