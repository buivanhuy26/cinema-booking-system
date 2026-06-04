package com.example.cinema_booking_system.mapper;

import com.example.cinema_booking_system.dto.TicketDto;
import com.example.cinema_booking_system.entity.Ticket;

public class TicketMapper {

    public static TicketDto toDto(Ticket ticket) {

        return TicketDto.builder()
                .id(ticket.getId())
                .ticketCode(ticket.getTicketCode())
                .qrCode(ticket.getQrCode())
                .price(ticket.getPrice())
                .customerType(ticket.getCustomerType())
                .status(ticket.getStatus())

                .bookingId(
                        ticket.getBooking() != null
                                ? ticket.getBooking().getId()
                                : null
                )

                .showtimeSeatId(
                        ticket.getShowtimeSeat() != null
                                ? ticket.getShowtimeSeat().getId()
                                : null
                )

                .seatNumber(
                        ticket.getShowtimeSeat() != null
                                && ticket.getShowtimeSeat().getSeat() != null
                                ? ticket.getShowtimeSeat().getSeat().getSeatNumber()
                                : null
                )

                .ticketPriceId(
                        ticket.getTicketPrice() != null
                                ? ticket.getTicketPrice().getId()
                                : null
                )

                .build();
    }
}