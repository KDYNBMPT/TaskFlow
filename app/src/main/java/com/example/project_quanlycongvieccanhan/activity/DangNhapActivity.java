package com.example.project_quanlycongvieccanhan.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.example.project_quanlycongvieccanhan.R;
import com.example.project_quanlycongvieccanhan.model.NguoiDung;
import com.example.project_quanlycongvieccanhan.sqlite.NguoiDungDAO;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.Objects;

import com.example.project_quanlycongvieccanhan.utility.SessionManager;

public class DangNhapActivity extends AppCompatActivity {
    private static final int REQUEST_CODE_TAO_TAI_KHOAN = 1772;
    TextInputLayout til_dn_tenDangNhap, til_dn_matKhau;
    TextInputEditText tiet_dn_tenDangNhap, tiet_dn_matKhau;
    TextView tv_dn_dangKy, tv_dn_thongBaoLoi;
    Button b_dn_dangNhap, b_dn_huyDangNhap;


    private void addViews() {
        til_dn_tenDangNhap = findViewById(R.id.til_dn_tenDangNhap);
        til_dn_matKhau = findViewById(R.id.til_dn_matKhau);
        tiet_dn_tenDangNhap = findViewById(R.id.tiet_dn_tenDangNhap);
        tiet_dn_matKhau = findViewById(R.id.tiet_dn_matKhau);
        tv_dn_dangKy = findViewById(R.id.tv_dn_dangKy);
        tv_dn_thongBaoLoi = findViewById(R.id.tv_dn_thongBaoLoi);
        b_dn_dangNhap = findViewById(R.id.b_dn_dangNhap);
        b_dn_huyDangNhap = findViewById(R.id.b_dn_huyDangNhap);
    }

    private void addEvents() {
        NguoiDungDAO nguoiDungDAO = new NguoiDungDAO(DangNhapActivity.this);
        tv_dn_dangKy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivityForResult(
                        new Intent(DangNhapActivity.this, DangKyActivity.class),
                        REQUEST_CODE_TAO_TAI_KHOAN
                );
            }
        });
        b_dn_dangNhap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tenDangNhap = tiet_dn_tenDangNhap.getText().toString().trim();
                String matKhau = tiet_dn_matKhau.getText().toString().trim();

                tv_dn_thongBaoLoi.setText("");
                til_dn_tenDangNhap.setError(null);
                til_dn_matKhau.setError(null);

                if (tenDangNhap.isEmpty() || matKhau.isEmpty()) {
                    tv_dn_thongBaoLoi.setText("Vui lòng nhập đầy đủ thông tin!");

                    til_dn_tenDangNhap.setError(tenDangNhap.isEmpty() ? "Tên đăng nhập không được để trống!" : null);
                    til_dn_matKhau.setError(tenDangNhap.isEmpty() ? "Mật khẩu không được để trống!" : null);

                    return;
                }

                if (matKhau.length() <= 8) til_dn_matKhau.setError("Mật khẩu phải từ 8 ký tự trở lên");

                NguoiDung nguoiDung = nguoiDungDAO.layNguoiDungTheoTenDangNhap(tenDangNhap);
                if (nguoiDung == null || !Objects.equals(nguoiDung.getMatKhau(), matKhau)) {
                    tv_dn_thongBaoLoi.setText("Tên đăng nhập hoặc mật khẩu không đúng");
                    return;
                }


                SessionManager.luuPhienDangNhap(
                        DangNhapActivity.this,
                        nguoiDung.getMaNguoiDung(),
                        nguoiDung.getTenDangNhap(),
                        nguoiDung.getTenNguoiDung()
                );

                Toast.makeText(DangNhapActivity.this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(DangNhapActivity.this, MainActivity.class));
                finish();
            }
        });
        b_dn_huyDangNhap.setOnClickListener(new View.OnClickListener() {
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
        setContentView(R.layout.activity_dang_nhap);

        addViews();
        addEvents();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE_TAO_TAI_KHOAN && resultCode == RESULT_OK && data != null) {
            tiet_dn_tenDangNhap.setText(data.getStringExtra("TEN_DANG_NHAP"));
            tiet_dn_matKhau.setText(data.getStringExtra("MAT_KHAU_DANG_NHAP"));
        }
    }
}