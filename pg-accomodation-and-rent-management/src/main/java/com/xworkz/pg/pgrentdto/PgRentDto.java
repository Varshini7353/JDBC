package com.xworkz.pg.pgrentdto;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class PgRentDto {

        private String pgName;
        private String ownerName;
        private String location;
        private double monthlyRent;
        private String sharingType;
        private int availableRooms;
        private boolean foodAvailable;
        private String tenantName;
        private double advanceAmount;
        private String paymentStatus;
        private String paymentMode;
    }
