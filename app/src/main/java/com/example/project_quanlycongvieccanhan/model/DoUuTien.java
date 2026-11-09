package com.example.project_quanlycongvieccanhan.model;

public enum DoUuTien {
    THAP("Thấp"), TRUNG_BINH("Trung bình"), CAO("Cao");

    private final String giaTri;

    DoUuTien(String giaTri) {
        this.giaTri = giaTri;
    }

    public String getGiaTri() {
        return giaTri;
    }
}
