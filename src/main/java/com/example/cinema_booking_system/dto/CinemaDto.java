package com.example.cinema_booking_system.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CinemaDto {

    private Long id;

    private String name;

    private String address;

    private String city;

    private String phone;

    private String email;

    private String imageUrl;

    private String description;

    private String status;
}