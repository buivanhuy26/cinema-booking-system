package com.example.cinema_booking_system.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingDto {

    private Long id;

    private String customerName;

    private String customerPhone;

    private BigDecimal totalPrice;

    private String bookingTime;

    private String bookingCode;

    private BigDecimal discountAmount;

    private BigDecimal finalPrice;

    private String expiredAt;

    private String status;

    private Long showtimeId;

    private String movieTitle;

    private String roomName;

    private Long userId;

    private String userName;
}