package com.example.bai05_ss13.repository;

import com.example.bai05_ss13.model.DonThuoc;

import java.util.List;
import java.util.Optional;

public interface DonThuocRepository {
    List<DonThuoc> findAll();

    List<DonThuoc> findByMaBenhNhan(String maBenhNhan);

    Optional<DonThuoc> findById(Long id);

    Optional<DonThuoc> findByIdWithChiTiet(Long id);

    void save(DonThuoc donThuoc);

    void update(DonThuoc donThuoc);

    void deleteById(Long id);
}

