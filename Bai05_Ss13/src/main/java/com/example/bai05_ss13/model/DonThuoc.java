package com.example.bai05_ss13.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "don_thuoc")
public class DonThuoc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Ma benh nhan khong duoc de trong")
    @Column(name = "ma_benh_nhan", nullable = false, length = 50)
    private String maBenhNhan;

    @NotBlank(message = "Ten thuoc khong duoc de trong")
    @Column(name = "ten_thuoc", nullable = false, length = 120)
    private String tenThuoc;

    @NotNull(message = "So luong khong duoc de trong")
    @Min(value = 0, message = "So luong thuoc khong duoc am")
    @Column(name = "so_luong", nullable = false)
    private Integer soLuong;

    @NotNull(message = "Ngay ke don khong duoc de trong")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "ngay_ke_don", nullable = false)
    private LocalDate ngayKeDon;

    @Column(name = "huong_dan", length = 500)
    private String huongDan;

    @OneToMany(mappedBy = "donThuoc", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ChiTietDonThuoc> chiTietThuocs = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMaBenhNhan() {
        return maBenhNhan;
    }

    public void setMaBenhNhan(String maBenhNhan) {
        this.maBenhNhan = maBenhNhan;
    }

    public String getTenThuoc() {
        return tenThuoc;
    }

    public void setTenThuoc(String tenThuoc) {
        this.tenThuoc = tenThuoc;
    }

    public Integer getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(Integer soLuong) {
        this.soLuong = soLuong;
    }

    public LocalDate getNgayKeDon() {
        return ngayKeDon;
    }

    public void setNgayKeDon(LocalDate ngayKeDon) {
        this.ngayKeDon = ngayKeDon;
    }

    public String getHuongDan() {
        return huongDan;
    }

    public void setHuongDan(String huongDan) {
        this.huongDan = huongDan;
    }

    public List<ChiTietDonThuoc> getChiTietThuocs() {
        return chiTietThuocs;
    }

    public void setChiTietThuocs(List<ChiTietDonThuoc> chiTietThuocs) {
        this.chiTietThuocs = chiTietThuocs;
    }
}

