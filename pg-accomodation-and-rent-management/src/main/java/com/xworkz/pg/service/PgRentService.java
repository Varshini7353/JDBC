package com.xworkz.pg.service;

import com.xworkz.pg.pgrentdto.PgRentDto;

import java.util.List;

public interface PgRentService {
    String savePgRentDetails(PgRentDto pgRentDto);

    PgRentDto getPgRentDetailsById(int id);

    List<PgRentDto> getAllPgRentDetails();

    List<String> getLocationbyPgname(String pgName);

    String updateRentById(double monthlyRent, int id);

    String deletePgRentById(int id);

   boolean checkPgName(String pgName);


}
