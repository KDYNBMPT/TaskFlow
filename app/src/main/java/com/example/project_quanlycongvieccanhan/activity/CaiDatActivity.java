package com.example.project_quanlycongvieccanhan.activity;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.example.project_quanlycongvieccanhan.R;
import com.example.project_quanlycongvieccanhan.sqlite.CongViecDAO;
import com.example.project_quanlycongvieccanhan.sqlite.NguoiDungDAO;
import com.example.project_quanlycongvieccanhan.utility.SessionManager;
import com.google.android.material.button.MaterialButton;


public class CaiDatActivity extends AppCompatActivity {
    TextView tv_cd_displayName, tv_cd_userName;
    ImageButton ib_cd_xoaTatCaCongViec;
    MaterialButton mb_cd_dangNhap, mb_cd_trangChu, mb_cd_trangCongViec, mb_cd_trangCaiDat;


    int maNguoiDung;

    private void addViews() {
        tv_cd_displayName = findViewById(R.id.tv_cd_displayName);
        tv_cd_userName = findViewById(R.id.tv_cd_userName);
        mb_cd_dangNhap = findViewById(R.id.mb_cd_dangNhap);
        mb_cd_trangChu = findViewById(R.id.mb_cd_trangChu);
        mb_cd_trangCongViec = findViewById(R.id.mb_cd_trangCongViec);
        mb_cd_trangCaiDat = findViewById(R.id.mb_cd_trangCaiDat);
        ib_cd_xoaTatCaCongViec = findViewById(R.id.ib_cd_xoaTatCaCongViec);

        maNguoiDung = SessionManager.layMaNguoiDung(CaiDatActivity.this);
    }

    private void addEvents() {
        CongViecDAO congViecDAO = new CongViecDAO(CaiDatActivity.this);
        NguoiDungDAO nguoiDungDAO = new NguoiDungDAO(CaiDatActivity.this);

        xuLyKhiDangNhap();

        ib_cd_xoaTatCaCongViec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Dialog dialog = new Dialog(CaiDatActivity.this);
                dialog.setContentView(R.layout.layout_dialog_xoa_tat_ca_cong_viec);

                Button b_xtccv_xacNhan = dialog.findViewById(R.id.b_xtccv_xacNhan);
                Button b_xtccv_huy = dialog.findViewById(R.id.b_xtccv_huy);

                b_xtccv_xacNhan.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        congViecDAO.xoaTatCaCongViec(maNguoiDung);
                        Toast.makeText(CaiDatActivity.this, "Tất cả công việc đã được xóa thành công", Toast.LENGTH_SHORT).show();
                        dialog.cancel();
                    }
                });

                b_xtccv_huy.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.cancel();
                    }
                });

                dialog.show();

                if (dialog.getWindow() != null) {
                    dialog.getWindow().setLayout(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.WRAP_CONTENT
                    );
                    dialog.getWindow().setBackgroundDrawable(
                            new android.graphics.drawable.ColorDrawable(android.graphics.Color.TRANSPARENT)
                    );
                }
            }
        });
        mb_cd_trangChu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(
                        new Intent(CaiDatActivity.this, MainActivity.class)
                );
                finish();
            }
        });
        mb_cd_trangCongViec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(
                        new Intent(CaiDatActivity.this, CongViecActivity.class)
                );
                finish();
            }
        });
        mb_cd_trangCaiDat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(CaiDatActivity.this, "Bạn hiện đã ở giao diện cài đạt của ứng dụng", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_cai_dat);

        addViews();
        addEvents();
    }

    @Override
    protected void onResume() {
        super.onResume();

        xuLyKhiDangNhap();
    }

    private void xuLyKhiDangNhap() {
        NguoiDungDAO nguoiDungDAO = new NguoiDungDAO(CaiDatActivity.this);

        if (SessionManager.daDangNhap(CaiDatActivity.this)) {
            tv_cd_displayName.setText(SessionManager.layTenNguoiDung(CaiDatActivity.this));
            tv_cd_userName.setText(SessionManager.layTenDangNhap(CaiDatActivity.this));

            mb_cd_dangNhap.setIconResource(R.drawable.ic_logout);
            mb_cd_dangNhap.setIconTintResource(R.color.red_50);
            mb_cd_dangNhap.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.red_600)));
            mb_cd_dangNhap.setText("Đăng xuất");
            mb_cd_dangNhap.setTextColor(getColor(R.color.red_50));

            mb_cd_dangNhap.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Dialog dialog = new Dialog(CaiDatActivity.this);
                    dialog.setContentView(R.layout.layout_dialog_dang_xuat);

                    Button b_dx_dangXuat = dialog.findViewById(R.id.b_dx_dangXuat);
                    Button b_dx_huy = dialog.findViewById(R.id.b_dx_huy);

                    b_dx_dangXuat.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            SessionManager.dangXuat(
                                    CaiDatActivity.this,
                                    nguoiDungDAO.layNguoiDungMacDinh().getMaNguoiDung()
                            );
                            Toast.makeText(CaiDatActivity.this, "Đăng xuất thành công", Toast.LENGTH_SHORT).show();
                            dialog.cancel();

                            tv_cd_displayName.setText("Tài khoản cục bộ");
                            tv_cd_userName.setText("Bạn đang sử dụng TaskFlow với tài khoản mặc định trên thiết bị này.");

                            mb_cd_dangNhap.setIconResource(R.drawable.ic_login);
                            mb_cd_dangNhap.setIconTintResource(R.color.blue_50);
                            mb_cd_dangNhap.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.blue_600)));
                            mb_cd_dangNhap.setText("Đăng nhập");
                            mb_cd_dangNhap.setTextColor(getColor(R.color.blue_50));

                            mb_cd_dangNhap.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    startActivity(
                                            new Intent(CaiDatActivity.this, DangNhapActivity.class)
                                    );
                                }
                            });


                        }
                    });
                    b_dx_huy.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            dialog.cancel();
                        }
                    });

                    dialog.show();

                    if (dialog.getWindow() != null) {
                        dialog.getWindow().setLayout(
                                ViewGroup.LayoutParams.MATCH_PARENT,
                                ViewGroup.LayoutParams.WRAP_CONTENT
                        );
                        dialog.getWindow().setBackgroundDrawable(
                                new android.graphics.drawable.ColorDrawable(android.graphics.Color.TRANSPARENT)
                        );
                    }
                }
            });
        } else {
            tv_cd_displayName.setText("Tài khoản cục bộ");
            tv_cd_userName.setText("Bạn đang sử dụng TaskFlow với tài khoản mặc định trên thiết bị này.");

            mb_cd_dangNhap.setIconResource(R.drawable.ic_login);
            mb_cd_dangNhap.setIconTintResource(R.color.blue_50);
            mb_cd_dangNhap.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.blue_600)));
            mb_cd_dangNhap.setText("Đăng nhập");
            mb_cd_dangNhap.setTextColor(getColor(R.color.blue_50));

            mb_cd_dangNhap.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startActivity(
                            new Intent(CaiDatActivity.this, DangNhapActivity.class)
                    );
                }
            });
        }

    }
}