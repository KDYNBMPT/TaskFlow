package com.example.project_quanlycongvieccanhan.model;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class CongViec {
    private int maCongViec;
    private String tenCongViec;
    private String moTa;
    private String doUuTien;
    private String trangThai;
    private String ngayTao;
    private String ngayDenHan;
    private String ngayCapNhat;
    private int maNguoiDung;

    public CongViec() {}

    public CongViec(int maCongViec, String tenCongViec, String moTa, String doUuTien, String trangThai, String ngayDenHan, String ngayCapNhat, int maNguoiDung) {
        this.maCongViec = maCongViec;
        this.tenCongViec = tenCongViec;
        this.moTa = moTa;
        this.doUuTien = doUuTien;
        this.trangThai = trangThai;
        this.ngayDenHan = ngayDenHan;
        this.ngayCapNhat = ngayCapNhat;
        this.maNguoiDung = maNguoiDung;
    }

    public CongViec(String tenCongViec, String moTa, String doUuTien, String trangThai, String ngayTao, String ngayDenHan, String ngayCapNhat, int maNguoiDung) {
        this.tenCongViec = tenCongViec;
        this.moTa = moTa;
        this.doUuTien = doUuTien;
        this.trangThai = trangThai;
        this.ngayTao = ngayTao;
        this.ngayDenHan = ngayDenHan;
        this.ngayCapNhat = ngayCapNhat;
        this.maNguoiDung = maNguoiDung;
    }

    public int getMaCongViec() {
        return maCongViec;
    }

    public void setMaCongViec(int maCongViec) {
        this.maCongViec = maCongViec;
    }

    public String getTenCongViec() {
        return tenCongViec;
    }

    public void setTenCongViec(String tenCongViec) {
        this.tenCongViec = tenCongViec;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public String getDoUuTien() {
        return doUuTien;
    }

    public void setDoUuTien(String doUuTien) {
        this.doUuTien = doUuTien;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(String ngayTao) {
        this.ngayTao = ngayTao;
    }

    public String getNgayDenHan() { return ngayDenHan; }

    public void setNgayDenHan(String ngayDenHan) {
        this.ngayDenHan = ngayDenHan;
    }

    public String getNgayCapNhat() {
        return ngayCapNhat;
    }

    public void setNgayCapNhat(String ngayCapNhat) {
        this.ngayCapNhat = ngayCapNhat;
    }

    public int getMaNguoiDung() {
        return maNguoiDung;
    }

    public void setMaNguoiDung(int maNguoiDung) {
        this.maNguoiDung = maNguoiDung;
    }


    // Kiểm tra xem công việc hiện tại nếu đang chưa hoàn thành và đã bị quá hạn
    public boolean isQuaHan() {
        if (ngayDenHan == null || ngayDenHan.isEmpty()) {
            return false;
        }

        if (trangThai == TrangThai.DA_HOAN_THANH.getGiaTri()) {
            return false;
        }

        String ngayHienTai = new SimpleDateFormat(
                "yyyy-MM-dd",
                Locale.getDefault()
        ).format(new Date());

        return ngayDenHan.compareTo(ngayHienTai) < 0;
    }
}