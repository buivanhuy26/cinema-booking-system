package com.example.cinema_booking_system.service;

import com.example.cinema_booking_system.entity.Combo;
import com.example.cinema_booking_system.repository.ComboRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComboService {

    private final ComboRepository comboRepository;

    public List<Combo> getAllCombos() {
        return comboRepository.findAll();
    }

    public Combo createCombo(Combo combo) {
        return comboRepository.save(combo);
    }

    public Combo getComboById(Long id) {
        return comboRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Combo not found"));
    }

    public Combo updateCombo(Long id, Combo updatedCombo) {
        Combo existingCombo = comboRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Combo not found"));

        existingCombo.setName(updatedCombo.getName());
        existingCombo.setDescription(updatedCombo.getDescription());
        existingCombo.setPrice(updatedCombo.getPrice());
        existingCombo.setImageUrl(updatedCombo.getImageUrl());
        existingCombo.setStatus(updatedCombo.getStatus());

        return comboRepository.save(existingCombo);
    }

    public void deleteCombo(Long id) {
        comboRepository.deleteById(id);
    }
}