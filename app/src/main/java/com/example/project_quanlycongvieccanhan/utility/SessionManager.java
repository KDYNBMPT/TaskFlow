
package com.example.project_quanlycongvieccanhan.utility;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME = "TaskFlowPreferences";

    private static final String KEY_MA_NGUOI_DUNG = "MA_NGUOI_DUNG";
    private static final String KEY_TEN_DANG_NHAP = "TEN_DANG_NHAP";
    private static final String KEY_TEN_NGUOI_DUNG = "TEN_NGUOI_DUNG";
    private static final String KEY_DA_DANG_NHAP = "DA_DANG_NHAP";


    // Lấy SharedPreferences
    private static SharedPreferences layPreferences(Context context) {
        return context.getApplicationContext().getSharedPreferences(
                PREF_NAME,
                Context.MODE_PRIVATE
        );
    }

    // Lưu thông tin phiên đăng nhập
    public static void luuPhienDangNhap(Context context, int maNguoiDung, String tenDangNhap, String tenNguoiDung) {
        layPreferences(context).edit()
                .putInt(KEY_MA_NGUOI_DUNG, maNguoiDung)
                .putString(KEY_TEN_DANG_NHAP, tenDangNhap)
                .putString(KEY_TEN_NGUOI_DUNG, tenNguoiDung)
                .putBoolean(KEY_DA_DANG_NHAP, true)
                .apply();
    }

    // Lấy mã người dùng hiện tại
    public static int layMaNguoiDung(Context context) {
        return layPreferences(context).getInt(KEY_MA_NGUOI_DUNG, -1);
    }

    // Lấy tên đăng nhập
    public static String layTenDangNhap(Context context) {
        return layPreferences(context).getString(KEY_TEN_DANG_NHAP, null);
    }

    // Lấy tên người dùng
    public static String layTenNguoiDung(Context context) {
        return layPreferences(context).getString(KEY_TEN_NGUOI_DUNG, null);
    }

    // Kiểm tra trạng thái đăng nhập
    public static boolean daDangNhap(Context context) {
        return layPreferences(context).getBoolean(KEY_DA_DANG_NHAP, false);
    }

    // Chuyển về tài khoản local
    public static void dangXuat(Context context, int maNguoiDungLocal) {
        layPreferences(context).edit()
                .putInt(KEY_MA_NGUOI_DUNG, maNguoiDungLocal)
                .putString(KEY_TEN_DANG_NHAP, "local_user")
                .putString(KEY_TEN_NGUOI_DUNG, "Người dùng")
                .putBoolean(KEY_DA_DANG_NHAP, false)
                .apply();
    }
}
