package com.example.project_quanlycongvieccanhan.sqlite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.project_quanlycongvieccanhan.model.NguoiDung;

public class NguoiDungDAO {
    private SQLiteDatabase db;

    public NguoiDungDAO(Context context) {
        DBHelper dbHelper = new DBHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    // Thêm người dùng
    public long themNguoiDung(NguoiDung nguoiDung) {
        ContentValues values = new ContentValues();
        values.put("TenNguoiDung", nguoiDung.getTenNguoiDung());
        values.put("TenDangNhap", nguoiDung.getTenDangNhap());
        values.put("MatKhau", nguoiDung.getMatKhau());

        return db.insert("NguoiDung", null, values);
    }

    // Lấy người dùng theo mã
    public NguoiDung layNguoiDungTheoMa(int maNguoiDung) {
        NguoiDung nguoiDung = null;
        Cursor cursor = db.query(
                "NguoiDung",
                null,
                "MaNguoiDung = ?",
                new String[]{String.valueOf(maNguoiDung)},
                null,
                null,
                null
        );
        try {
            if (cursor.moveToFirst()) {
                nguoiDung = chuyenCursorThanhNguoiDung(cursor);
            }
        } finally {
            cursor.close();
        }
        return nguoiDung;
    }

    // Lấy người dùng theo tên đăng nhập
    public NguoiDung layNguoiDungTheoTenDangNhap(String tenDangNhap) {
        NguoiDung nguoiDung = null;
        Cursor cursor = db.query(
                "NguoiDung",
                null,
                "TenDangNhap = ?",
                new String[]{tenDangNhap},
                null,
                null,
                null
        );
        try {
            if (cursor.moveToFirst()) {
                nguoiDung = chuyenCursorThanhNguoiDung(cursor);
            }
        } finally {
            cursor.close();
        }

        return nguoiDung;
    }

    // Lấy tài khoản mặc định
    public NguoiDung layNguoiDungMacDinh() {
        return layNguoiDungTheoTenDangNhap("local_user");
    }

    // Cập nhật thông tin người dùng
    public int capNhatNguoiDung(NguoiDung nguoiDung) {
        ContentValues values = new ContentValues();
        values.put("TenNguoiDung", nguoiDung.getTenNguoiDung());
        values.put("TenDangNhap", nguoiDung.getTenDangNhap());
        if (nguoiDung.getMatKhau() == null) {
            values.putNull("MatKhau");
        } else {
            values.put("MatKhau", nguoiDung.getMatKhau());
        }
        return db.update(
                "NguoiDung",
                values,
                "MaNguoiDung = ?",
                new String[]{
                        String.valueOf(nguoiDung.getMaNguoiDung())
                }
        );
    }

    // Xóa người dùng theo mã
    public int xoaNguoiDung(int maNguoiDung) {
        return db.delete(
                "NguoiDung",
                "MaNguoiDung = ?",
                new String[]{String.valueOf(maNguoiDung)}
        );
    }

    // Chuyển dữ liệu từ Cursor thành Object NguoiDung
    private NguoiDung chuyenCursorThanhNguoiDung(Cursor cursor) {
        NguoiDung nguoiDung = new NguoiDung();
        nguoiDung.setMaNguoiDung(
                cursor.getInt(cursor.getColumnIndexOrThrow("MaNguoiDung"))
        );
        nguoiDung.setTenNguoiDung(
                cursor.getString(cursor.getColumnIndexOrThrow("TenNguoiDung"))
        );
        nguoiDung.setTenDangNhap(
                cursor.getString(cursor.getColumnIndexOrThrow("TenDangNhap"))
        );
        nguoiDung.setMatKhau(
                cursor.getString(cursor.getColumnIndexOrThrow("MatKhau"))
        );
        return nguoiDung;
    }

}
