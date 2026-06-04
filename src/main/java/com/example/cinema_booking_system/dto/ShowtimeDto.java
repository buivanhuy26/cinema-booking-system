package com.example.cinema_booking_system.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShowtimeDto {

    private Long id;

    private Long movieId;

    private String movieTitle;

    private Long roomId;

    private String roomName;

    private Long cinemaId;

    private String cinemaName;

    private String startTime;

    private String endTime;

    private BigDecimal basePrice;

    private String formatType;

    private String status;
}