
package com.example.project_quanlycongvieccanhan.sqlite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.project_quanlycongvieccanhan.model.CongViec;
import com.example.project_quanlycongvieccanhan.model.TrangThai;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CongViecDAO {

    private SQLiteDatabase db;

    // Constructor
    public CongViecDAO(Context context) {
        DBHelper dbHelper = new DBHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    // Thêm 1 công việc
    public long themCongViec(CongViec congViec) {
        ContentValues values = new ContentValues();
        values.put("TenCongViec", congViec.getTenCongViec());

        if (congViec.getMoTa() == null) {
            values.putNull("MoTa");
        } else {
            values.put("MoTa", congViec.getMoTa());
        }

        values.put("DoUuTien", congViec.getDoUuTien());
        values.put("TrangThai", congViec.getTrangThai());
        values.put("NgayTao", congViec.getNgayTao());

        if (congViec.getNgayDenHan() == null) {
            values.putNull("NgayDenHan");
        } else {
            values.put("NgayDenHan", congViec.getNgayDenHan());
        }
        values.put("NgayCapNhat", congViec.getNgayCapNhat());
        values.put("MaNguoiDung", congViec.getMaNguoiDung());
        return db.insert("CongViec", null, values);
    }

    // Lấy tất cả công việc của 1 người dùng
    public List<CongViec> layTatCaCongViec(int maNguoiDung) {
        List<CongViec> danhSach = new ArrayList<>();
        Cursor cursor = db.query(
                "CongViec",
                null,
                "MaNguoiDung = ?",
                new String[]{String.valueOf(maNguoiDung)},
                null,
                null,
                "NgayTao DESC"
        );
        try {
            while (cursor.moveToNext()) {
                danhSach.add(chuyenCursorThanhCongViec(cursor));
            }
        } finally {
            cursor.close();
        }
        return danhSach;
    }

    // Lấy một công việc theo mã
    public CongViec layCongViecTheoMa(int maCongViec, int maNguoiDung) {
        CongViec congViec = null;
        Cursor cursor = db.query(
                "CongViec",
                null,
                "MaCongViec = ? AND MaNguoiDung = ?",
                new String[]{
                        String.valueOf(maCongViec),
                        String.valueOf(maNguoiDung)
                },
                null,
                null,
                null
        );
        try {
            if (cursor.moveToFirst()) {
                congViec = chuyenCursorThanhCongViec(cursor);
            }
        } finally {
            cursor.close();
        }
        return congViec;
    }

    // Cập nhật công viêc
    public int capNhatCongViec(CongViec congViec) {
        ContentValues values = new ContentValues();
        values.put("TenCongViec", congViec.getTenCongViec());
        if (congViec.getMoTa() == null) {
            values.putNull("MoTa");
        } else {
            values.put("MoTa", congViec.getMoTa());
        }
        values.put("DoUuTien", congViec.getDoUuTien());
        values.put("TrangThai", congViec.getTrangThai());
        values.put("NgayDenHan", congViec.getNgayDenHan());
        values.put("NgayCapNhat", congViec.getNgayCapNhat());
        return db.update(
                "CongViec",
                values,
                "MaCongViec = ? AND MaNguoiDung = ?",
                new String[]{
                        String.valueOf(congViec.getMaCongViec()),
                        String.valueOf(congViec.getMaNguoiDung())
                }
        );
    }

    // Xóa một công việc của 1 người dùng
    public int xoaCongViec(int maCongViec, int maNguoiDung) {
        return db.delete(
                "CongViec",
                "MaCongViec = ? AND MaNguoiDung = ?",
                new String[]{
                        String.valueOf(maCongViec),
                        String.valueOf(maNguoiDung)
                }
        );
    }

    // Xóa tất cả cong việc của 1 người dùng
    public int xoaTatCaCongViec(int maNguoiDung) {
        return db.delete(
                "CongViec",
                "MaNguoiDung = ?",
                new String[]{String.valueOf(maNguoiDung)}
        );
    }


    // Tìm công việc theo tên
    public List<CongViec> timKiemCongViec(String tuKhoa, int maNguoiDung) {
        List<CongViec> danhSach = new ArrayList<>();
        Cursor cursor = db.query(
                "CongViec",
                null,
                "MaNguoiDung = ? AND TenCongViec LIKE ?",
                new String[]{
                        String.valueOf(maNguoiDung),
                        "%" + tuKhoa + "%"
                },
                null,
                null,
                "NgayTao DESC"
        );
        try {
            while (cursor.moveToNext()) {
                danhSach.add(chuyenCursorThanhCongViec(cursor));
            }
        } finally {
            cursor.close();
        }
        return danhSach;
    }

    // Lọc công việc theo trạng thái để hiển thị
    public List<CongViec> locCongViecTheoTrangThai(String trangThai, int maNguoiDung) {
        List<CongViec> danhSach = new ArrayList<>();
        Cursor cursor;
        if (Objects.equals(trangThai, TrangThai.QUA_HAN.getGiaTri())) {
            cursor = db.query(
                    "CongViec",
                    null,
                    "MaNguoiDung = ? " +
                            "AND TrangThai != ? " +
                            "AND NgayDenHan IS NOT NULL " +
                            "AND date(NgayDenHan) < date('now', 'localtime')",
                    new String[]{
                            String.valueOf(maNguoiDung),
                            TrangThai.DA_HOAN_THANH.getGiaTri()
                    },
                    null,
                    null,
                    "NgayTao DESC"
            );
        }
        else {
            cursor = db.query(
                    "CongViec",
                    null,
                    "MaNguoiDung = ? AND TrangThai = ?" +
                            "AND (NgayDenHan IS NULL " +
                            "OR date(NgayDenHan) >= date('now', 'localtime'))",
                    new String[]{
                            String.valueOf(maNguoiDung),
                            trangThai
                    },
                    null,
                    null,
                    "NgayTao DESC"
            );
        }
        try {
            while (cursor.moveToNext()) {
                danhSach.add(chuyenCursorThanhCongViec(cursor));
            }
        } finally {
            cursor.close();
        }
        return danhSach;
    }


    // Láy 5 công việc sắp đến hạn
    public List<CongViec> layCongViecSapDenHan(int maNguoiDung) {
        List<CongViec> danhSach = new ArrayList<>();
        Cursor cursor = db.query(
                "CongViec",
                null,
                "MaNguoiDung = ? " +
                        "AND TrangThai != ? " +
                        "AND NgayDenHan IS NOT NULL " +
                        "AND date(NgayDenHan) >= date('now', 'localtime')",
                new String[]{
                        String.valueOf(maNguoiDung),
                        TrangThai.DA_HOAN_THANH.getGiaTri()
                },
                null,
                null,
                "NgayDenHan ASC",
                "5"
        );
        try {
            while (cursor.moveToNext()) {
                danhSach.add(chuyenCursorThanhCongViec(cursor));
            }
        } finally {
            cursor.close();
        }
        return danhSach;
    }

    // Lấy 5 công việc gần đây
    public List<CongViec> layCongViecGanDay(int maNguoiDung) {
        List<CongViec> danhSach = new ArrayList<>();
        Cursor cursor = db.query(
                "CongViec",
                null,
                "MaNguoiDung = ?",
                new String[]{String.valueOf(maNguoiDung)},
                null,
                null,
                "NgayTao DESC",
                "5"
        );
        try {
            while (cursor.moveToNext()) {
                danhSach.add(chuyenCursorThanhCongViec(cursor));
            }
        } finally {
            cursor.close();
        }
        return danhSach;
    }

    // Đếm tổng số công việc
    public int demTongCongViec(int maNguoiDung) {
        return demCongViec(
                "MaNguoiDung = ?",
                new String[]{String.valueOf(maNguoiDung)}
        );
    }

    // Đếm số lượng công việc theo trạng thái
    public int demCongViecTheoTrangThai(String trangThai, int maNguoiDung) {
        if (Objects.equals(trangThai, TrangThai.QUA_HAN.getGiaTri())) {
            // Đếm công việc quá hạn
            return demCongViec(
                    "MaNguoiDung = ? " +
                            "AND TrangThai != ? " +
                            "AND NgayDenHan IS NOT NULL " +
                            "AND date(NgayDenHan) < date('now', 'localtime')",
                    new String[]{
                            String.valueOf(maNguoiDung),
                            TrangThai.DA_HOAN_THANH.getGiaTri()
                    }
            );
        } else {
            // Đếm công việc theo trạng thái và chưa quá hạn
            return demCongViec(
                    "MaNguoiDung = ? " +
                            "AND TrangThai = ? " +
                            "AND (NgayDenHan IS NULL " +
                            "OR date(NgayDenHan) >= date('now', 'localtime'))",
                    new String[]{
                            String.valueOf(maNguoiDung),
                            trangThai
                    }
            );
        }
    }

    // Đếm số luượng công việc theo điều kiện
    private int demCongViec(String dieuKien, String[] dieuKienThamSo) {
        int ketQua = 0;
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM CongViec WHERE " + dieuKien,
                dieuKienThamSo
        );
        try {
            if (cursor.moveToFirst()) {
                ketQua = cursor.getInt(0);
            }
        } finally {
            cursor.close();
        }
        return ketQua;
    }

    // Chuyển cursor thành object CongViec
    private CongViec chuyenCursorThanhCongViec(Cursor cursor) {
        CongViec congViec = new CongViec();
        congViec.setMaCongViec(
                cursor.getInt(cursor.getColumnIndexOrThrow("MaCongViec"))
        );
        congViec.setTenCongViec(
                cursor.getString(cursor.getColumnIndexOrThrow("TenCongViec"))
        );
        congViec.setMoTa(
                cursor.getString(cursor.getColumnIndexOrThrow("MoTa"))
        );
        congViec.setDoUuTien(
                cursor.getString(cursor.getColumnIndexOrThrow("DoUuTien"))
        );
        congViec.setTrangThai(
                cursor.getString(cursor.getColumnIndexOrThrow("TrangThai"))
        );
        congViec.setNgayTao(
                cursor.getString(cursor.getColumnIndexOrThrow("NgayTao"))
        );
        congViec.setNgayDenHan(
                cursor.getString(cursor.getColumnIndexOrThrow("NgayDenHan"))
        );
        congViec.setNgayCapNhat(
                cursor.getString(cursor.getColumnIndexOrThrow("NgayCapNhat"))
        );
        congViec.setMaNguoiDung(
                cursor.getInt(cursor.getColumnIndexOrThrow("MaNguoiDung"))
        );
        return congViec;
    }
}