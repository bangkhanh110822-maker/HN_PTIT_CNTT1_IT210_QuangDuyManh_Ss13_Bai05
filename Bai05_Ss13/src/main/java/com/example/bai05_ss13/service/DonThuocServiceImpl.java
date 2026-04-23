package com.example.bai05_ss13.service;

import com.example.bai05_ss13.model.DonThuoc;
import com.example.bai05_ss13.repository.DonThuocRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class DonThuocServiceImpl implements DonThuocService {

    private final DonThuocRepository donThuocRepository;

    public DonThuocServiceImpl(DonThuocRepository donThuocRepository) {
        this.donThuocRepository = donThuocRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DonThuoc> getAll() {
        return donThuocRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<DonThuoc> searchByMaBenhNhan(String maBenhNhan) {
        return donThuocRepository.findByMaBenhNhan(maBenhNhan);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DonThuoc> getById(Long id) {
        return donThuocRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DonThuoc> getByIdWithChiTiet(Long id) {
        return donThuocRepository.findByIdWithChiTiet(id);
    }

    @Override
    @Transactional
    public void create(DonThuoc donThuoc) {
        donThuocRepository.save(donThuoc);
    }

    @Override
    @Transactional
    public void update(DonThuoc donThuoc) {
        donThuocRepository.update(donThuoc);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        donThuocRepository.deleteById(id);
    }
}

