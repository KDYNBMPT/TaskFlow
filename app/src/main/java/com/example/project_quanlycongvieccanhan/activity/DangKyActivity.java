package com.example.project_quanlycongvieccanhan.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.example.project_quanlycongvieccanhan.R;
import com.example.project_quanlycongvieccanhan.model.NguoiDung;
import com.example.project_quanlycongvieccanhan.sqlite.CongViecDAO;
import com.example.project_quanlycongvieccanhan.sqlite.NguoiDungDAO;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Objects;

public class DangKyActivity extends AppCompatActivity {
    TextInputLayout til_dk_tenNguoiDung, til_dk_tenDangNhap, til_dk_matKhau, til_dk_nhapLaiMatKhau;
    TextInputEditText tiet_dk_tenNguoiDung, tiet_dk_tenDangNhap, tiet_dk_matKhau, tiet_dk_nhapLaiMatKhau;
    TextView tv_dk_dangNhap, tv_dk_thongBaoLoi;
    Button b_dk_dangKy, b_dk_huyDangKy;

    private void addViews() {
        til_dk_tenNguoiDung = findViewById(R.id.til_dk_tenNguoiDung);
        til_dk_tenDangNhap = findViewById(R.id.til_dk_tenDangNhap);
        til_dk_matKhau = findViewById(R.id.til_dk_matKhau);
        til_dk_nhapLaiMatKhau = findViewById(R.id.til_dk_nhapLaiMatKhau);
        tiet_dk_tenNguoiDung = findViewById(R.id.tiet_dk_tenNguoiDung);
        tiet_dk_tenDangNhap = findViewById(R.id.tiet_dk_tenDangNhap);
        tiet_dk_matKhau = findViewById(R.id.tiet_dk_matKhau);
        tiet_dk_nhapLaiMatKhau = findViewById(R.id.tiet_dk_nhapLaiMatKhau);
        tv_dk_dangNhap = findViewById(R.id.tv_dk_dangNhap);
        tv_dk_thongBaoLoi = findViewById(R.id.tv_dk_thongBaoLoi);
        b_dk_dangKy = findViewById(R.id.b_dk_dangKy);
        b_dk_huyDangKy = findViewById(R.id.b_dk_huyDangKy);
    }

    private void addEvents() {
        NguoiDungDAO nguoiDungDAO = new NguoiDungDAO(DangKyActivity.this);
        tv_dk_dangNhap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        b_dk_dangKy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tenNguoiDung = tiet_dk_tenNguoiDung.getText().toString().trim();
                String tenDangNhap = tiet_dk_tenDangNhap.getText().toString().trim();
                String matKhau = tiet_dk_matKhau.getText().toString().trim();
                String nhapLaiMatKhau = tiet_dk_nhapLaiMatKhau.getText().toString().trim();

                tv_dk_thongBaoLoi.setText("");
                til_dk_tenDangNhap.setError(null);
                til_dk_tenNguoiDung.setError(null);
                til_dk_matKhau.setError(null);
                til_dk_nhapLaiMatKhau.setError(null);

                if (tenNguoiDung.isEmpty() || tenDangNhap.isEmpty() || matKhau.isEmpty() || nhapLaiMatKhau.isEmpty()) {
                    tv_dk_thongBaoLoi.setText("Vui lòng nhập đầy đủ thông tin!");

                    til_dk_tenDangNhap.setError(tenDangNhap.isEmpty() ? "Tên đăng nhập không được để trống!" : null);
                    til_dk_tenNguoiDung.setError(tenDangNhap.isEmpty() ? "Tên người dùng không được để trống!" : null);
                    til_dk_matKhau.setError(tenDangNhap.isEmpty() ? "Mật khẩu không được để trống!" : null);
                    til_dk_nhapLaiMatKhau.setError(tenDangNhap.isEmpty() ? "Mật khẩu nhập lại không được để trống!" : null);

                    return;
                }

                if (nguoiDungDAO.layNguoiDungTheoTenDangNhap(tiet_dk_tenDangNhap.getText().toString()) != null) {
                    til_dk_tenNguoiDung.setError("Tên người dùng đã tồn tại!");
                    return;
                }

                if (matKhau.length() <= 8 || nhapLaiMatKhau.length() <= 8) {
                    til_dk_matKhau.setError(matKhau.length() <= 8 ? "Mật khẩu phải từ 8 ký tự trở lên" : null);
                    til_dk_nhapLaiMatKhau.setError(nhapLaiMatKhau.length() <= 8 ? "Mật khẩu phải từ 8 ký tự trở lên" : null);
                    return;
                }

                if (!Objects.equals(matKhau, nhapLaiMatKhau)) {
                    til_dk_matKhau.setError("Mật khẩu không khớp");
                    til_dk_nhapLaiMatKhau.setError("Mật khẩu không khớp");
                    tv_dk_thongBaoLoi.setText("Mật khẩu và mật khẩu nhập lại không khớp");
                    return;
                }

                NguoiDung nguoiDung = new NguoiDung(
                        tiet_dk_tenNguoiDung.getText().toString(),
                        tiet_dk_tenDangNhap.getText().toString(),
                        tiet_dk_matKhau.getText().toString()
                );

                nguoiDungDAO.themNguoiDung(nguoiDung);
                Toast.makeText(DangKyActivity.this, "Tạo tài khoản thành công", Toast.LENGTH_SHORT).show();

                setResult(
                        RESULT_OK,
                        new Intent().putExtra("TEN_DANG_NHAP", tiet_dk_tenDangNhap.getText().toString())
                                .putExtra("MAT_KHAU_DANG_NHAP", tiet_dk_matKhau.getText().toString())
                );
                finish();
            }
        });
        b_dk_huyDangKy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dang_ky);

        addViews();
        addEvents();
    }
}