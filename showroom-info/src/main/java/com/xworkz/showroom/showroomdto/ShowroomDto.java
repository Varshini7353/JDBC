package com.xworkz.showroom.showroomdto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@ToString
@AllArgsConstructor
public class ShowroomDto {

    private int showroomId;
    private String showRoomName;
    private String ownerName;
    private String location;
    private String city;
    private long phoneNumber;
    private int noOfEmployees;
    private String registrationNumber;
    private String openingTime;
    private String closingTime;
}
