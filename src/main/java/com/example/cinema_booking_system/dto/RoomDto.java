package com.example.cinema_booking_system.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoomDto {

    private Long id;

    private String name;

    private String status;

    private Long cinemaId;

    private String cinemaName;
}