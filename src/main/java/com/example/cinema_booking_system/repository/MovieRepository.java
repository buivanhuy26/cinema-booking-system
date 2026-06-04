package com.example.cinema_booking_system.repository;

import com.example.cinema_booking_system.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
}

