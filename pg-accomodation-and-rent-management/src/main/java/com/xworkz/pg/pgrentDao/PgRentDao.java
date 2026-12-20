package com.xworkz.pg.pgrentDao;

import com.xworkz.pg.pgrentdto.PgRentDto;
import java.util.List;

public interface PgRentDao {

    int savePgRentDetails(PgRentDto pgRentDto);


    PgRentDto getPgRentDetailsById(int id);

    List<PgRentDto> getAllPgRentDetails();

    List<String> getLocationbyPgname(String pgName);

    int updateRentById(double monthlyRent, int id);

    int deletePgRentById(int id);

    boolean checkPgName(String pgName);

}

