package com.example.cinema_booking_system.controller;

import com.example.cinema_booking_system.entity.Combo;
import com.example.cinema_booking_system.service.ComboService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/combos")
@RequiredArgsConstructor
public class ComboController {

    private final ComboService comboService;

    @GetMapping
    public List<Combo> getAllCombos() {
        return comboService.getAllCombos();
    }

    @PostMapping
    public Combo createCombo(@RequestBody Combo combo) {
        return comboService.createCombo(combo);
    }

    @GetMapping("/{id}")
    public Combo getComboById(@PathVariable Long id) {
        return comboService.getComboById(id);
    }

    @PutMapping("/{id}")
    public Combo updateCombo(
            @PathVariable Long id,
            @RequestBody Combo combo
    ) {
        return comboService.updateCombo(id, combo);
    }

    @DeleteMapping("/{id}")
    public void deleteCombo(@PathVariable Long id) {
        comboService.deleteCombo(id);
    }
}