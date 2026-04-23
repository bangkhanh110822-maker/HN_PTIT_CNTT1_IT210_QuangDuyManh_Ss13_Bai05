package com.example.bai05_ss13.model;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DonThuocValidationTest {

    @Test
    void shouldRejectNegativeSoLuong() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();

        DonThuoc donThuoc = new DonThuoc();
        donThuoc.setMaBenhNhan("BN001");
        donThuoc.setTenThuoc("Paracetamol");
        donThuoc.setSoLuong(-1);
        donThuoc.setNgayKeDon(LocalDate.now());

        boolean hasViolation = !validator.validate(donThuoc).isEmpty();
        assertTrue(hasViolation);
        factory.close();
    }

    @Test
    void shouldAcceptValidSoLuong() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();

        DonThuoc donThuoc = new DonThuoc();
        donThuoc.setMaBenhNhan("BN001");
        donThuoc.setTenThuoc("Paracetamol");
        donThuoc.setSoLuong(2);
        donThuoc.setNgayKeDon(LocalDate.now());

        boolean hasViolation = !validator.validate(donThuoc).isEmpty();
        assertFalse(hasViolation);
        factory.close();
    }
}

