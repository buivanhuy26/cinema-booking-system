package com.example.cinema_booking_system.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketDto {

    private Long id;

    private String ticketCode;

    private String qrCode;

    private BigDecimal price;

    private String customerType;

    private String status;

    private Long bookingId;

    private Long showtimeSeatId;

    private String seatNumber;

    private Long ticketPriceId;
}