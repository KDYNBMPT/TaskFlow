package com.example.project_quanlycongvieccanhan.model;

public enum TrangThai {
    CHUA_THUC_HIEN("Chưa thực hiện"),
    DANG_THUC_HIEN("Đang thực hiện"),
    DA_HOAN_THANH("Đã hoàn thành"),
    QUA_HAN("Quá hạn");
    private final String giaTri;

    TrangThai(String giaTri) {
        this.giaTri = giaTri;
    }

    public String getGiaTri() {
        return giaTri;
    }
}
