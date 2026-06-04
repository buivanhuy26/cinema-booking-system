package com.example.cinema_booking_system.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "movies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Integer duration;

    private String genre;

    private LocalDate releaseDate;

    private String posterUrl;

    private String bannerUrl;

    private String trailerUrl;

    private String director;

    @Column(columnDefinition = "TEXT")
    private String actors;

    private String language;

    private String country;

    private String ageRating;

    private String status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}