package com.example.cinema_booking_system.service;

import com.example.cinema_booking_system.entity.Voucher;
import com.example.cinema_booking_system.repository.VoucherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VoucherService {

    private final VoucherRepository voucherRepository;

    public List<Voucher> getAllVouchers() {
        return voucherRepository.findAll();
    }

    public Voucher createVoucher(Voucher voucher) {
        return voucherRepository.save(voucher);
    }

    public Voucher getVoucherById(Long id) {
        return voucherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Voucher not found"));
    }

    public Voucher updateVoucher(Long id, Voucher updatedVoucher) {
        Voucher existingVoucher = voucherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Voucher not found"));

        existingVoucher.setCode(updatedVoucher.getCode());
        existingVoucher.setDiscountType(updatedVoucher.getDiscountType());
        existingVoucher.setDiscountValue(updatedVoucher.getDiscountValue());
        existingVoucher.setMaxDiscount(updatedVoucher.getMaxDiscount());
        existingVoucher.setMinOrderAmount(updatedVoucher.getMinOrderAmount());
        existingVoucher.setStartDate(updatedVoucher.getStartDate());
        existingVoucher.setExpiryDate(updatedVoucher.getExpiryDate());
        existingVoucher.setUsageLimit(updatedVoucher.getUsageLimit());
        existingVoucher.setUsedCount(updatedVoucher.getUsedCount());
        existingVoucher.setStatus(updatedVoucher.getStatus());

        return voucherRepository.save(existingVoucher);
    }

    public void deleteVoucher(Long id) {
        voucherRepository.deleteById(id);
    }
}