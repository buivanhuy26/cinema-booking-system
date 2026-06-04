package com.example.cinema_booking_system.mapper;

import com.example.cinema_booking_system.dto.BookingDto;
import com.example.cinema_booking_system.entity.Booking;

public class BookingMapper {

    public static BookingDto toDto(Booking booking) {

        return BookingDto.builder()
                .id(booking.getId())
                .customerName(booking.getCustomerName())
                .customerPhone(booking.getCustomerPhone())
                .totalPrice(booking.getTotalPrice())
                .bookingCode(booking.getBookingCode())
                .discountAmount(booking.getDiscountAmount())
                .finalPrice(booking.getFinalPrice())
                .status(booking.getStatus())

                .bookingTime(
                        booking.getBookingTime() != null
                                ? booking.getBookingTime().toString()
                                : null
                )
                .expiredAt(
                        booking.getExpiredAt() != null
                                ? booking.getExpiredAt().toString()
                                : null
                )

                .showtimeId(
                        booking.getShowtime() != null
                                ? booking.getShowtime().getId()
                                : null
                )
                .movieTitle(
                        booking.getShowtime() != null
                                && booking.getShowtime().getMovie() != null
                                ? booking.getShowtime().getMovie().getTitle()
                                : null
                )
                .roomName(
                        booking.getShowtime() != null
                                && booking.getShowtime().getRoom() != null
                                ? booking.getShowtime().getRoom().getName()
                                : null
                )

                .userId(
                        booking.getUser() != null
                                ? booking.getUser().getId()
                                : null
                )
                .userName(
                        booking.getUser() != null
                                ? booking.getUser().getFullName()
                                : null
                )

                .build();
    }
}