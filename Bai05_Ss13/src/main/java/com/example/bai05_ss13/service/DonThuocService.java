package com.example.bai05_ss13.service;

import com.example.bai05_ss13.model.DonThuoc;

import java.util.List;
import java.util.Optional;

public interface DonThuocService {
    List<DonThuoc> getAll();

    List<DonThuoc> searchByMaBenhNhan(String maBenhNhan);

    Optional<DonThuoc> getById(Long id);

    Optional<DonThuoc> getByIdWithChiTiet(Long id);

    void create(DonThuoc donThuoc);

    void update(DonThuoc donThuoc);

    void delete(Long id);
}

