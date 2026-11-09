package com.example.project_quanlycongvieccanhan.sqlite;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;

public class DBHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "QuanLyCongViec.sqlite";
    public static final int DB_VERSION = 1;
    public DBHelper(@Nullable Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tạo bảng NguoiDung
        String createNguoiDung = "CREATE TABLE IF NOT EXISTS NguoiDung (" +
                                 "MaNguoiDung INTEGER PRIMARY KEY AUTOINCREMENT, " +
                                 "TenNguoiDung TEXT NOT NULL, " +
                                 "TenDangNhap TEXT NOT NULL UNIQUE, " +
                                 "MatKhau TEXT NOT NULL" +
                                 ")";
        db.execSQL(createNguoiDung);

        // Tạo bảng CongViec
        String createCongViec = "CREATE TABLE IF NOT EXISTS CongViec (" +
                                "MaCongViec INTEGER PRIMARY KEY AUTOINCREMENT, " +
                                "TenCongViec TEXT NOT NULL, " +
                                "MoTa TEXT, " +
                                "DoUuTien TEXT NOT NULL, " +
                                "TrangThai TEXT NOT NULL, " +
                                "NgayTao TEXT NOT NULL, " +
                                "NgayDenHan TEXT, " +
                                "NgayCapNhat TEXT NOT NULL, " +
                                "MaNguoiDung INTEGER NOT NULL, " +
                                "FOREIGN KEY (MaNguoiDung) " +
                                "REFERENCES NguoiDung(MaNguoiDung) " +
                                "ON DELETE CASCADE" +
                                ")";
        db.execSQL(createCongViec);

        // THêm người dùng mặc định
        String insert_localUser = "insert into NguoiDung (TenNguoiDung, TenDangNhap, MatKhau) values" +
                                  "('Người dùng', 'local_user', 'local_user')";
        db.execSQL(insert_localUser);

        String insert_task = "insert into CongViec (TenCongViec, MoTa, DoUuTien, TrangThai, NgayTao, NgayDenHan, NgayCapNhat, MaNguoiDung) values" +
                             "('test name', 'test description', 'Thấp', 'Chưa thực hiện', '2026-10-02', '2026-11-01', '2026-10-25', 1)";
        db.execSQL(insert_task);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
