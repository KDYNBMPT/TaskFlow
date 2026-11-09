package com.example.project_quanlycongvieccanhan.activity;

import android.app.Dialog;
import android.content.Intent;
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
import com.example.project_quanlycongvieccanhan.model.CongViec;
import com.example.project_quanlycongvieccanhan.model.DoUuTien;
import com.example.project_quanlycongvieccanhan.model.TrangThai;
import com.example.project_quanlycongvieccanhan.sqlite.CongViecDAO;
import com.example.project_quanlycongvieccanhan.utility.SessionManager;
import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;

public class ThongTinCongViecActivity extends AppCompatActivity {
    ImageButton ib_ttcv_quayLai;
    TextView tv_ttcv_tenCongViec, tv_ttcv_doUuTien, tv_ttcv_trangThai, tv_ttcv_maCongViec, tv_ttcv_moTaCongViec,
             tv_ttcv_ngayDenHan, tv_ttcv_ngayTao, tv_ttcv_ngayCapNhatLanCuoi;
    MaterialButton mb_ttcv_danhDauHoanThanh, mb_ttcv_chinhSuaCongViec, mb_ttcv_xoaCongViec;

    int maCongViec, maNguoiDung;

    private void addViews() {
        ib_ttcv_quayLai = findViewById(R.id.ib_ttcv_quayLai);
        tv_ttcv_tenCongViec = findViewById(R.id.tv_ttcv_tenCongViec);
        tv_ttcv_doUuTien = findViewById(R.id.tv_ttcv_doUuTien);
        tv_ttcv_trangThai = findViewById(R.id.tv_ttcv_trangThai);
        tv_ttcv_maCongViec = findViewById(R.id.tv_ttcv_maCongViec);
        tv_ttcv_moTaCongViec = findViewById(R.id.tv_ttcv_moTaCongViec);
        tv_ttcv_ngayDenHan = findViewById(R.id.tv_ttcv_ngayDenHan);
        tv_ttcv_ngayTao = findViewById(R.id.tv_ttcv_ngayTao);
        tv_ttcv_ngayCapNhatLanCuoi = findViewById(R.id.tv_ttcv_ngayCapNhatLanCuoi);
        mb_ttcv_danhDauHoanThanh = findViewById(R.id.mb_ttcv_danhDauHoanThanh);
        mb_ttcv_chinhSuaCongViec = findViewById(R.id.mb_ttcv_chinhSuaCongViec);
        mb_ttcv_xoaCongViec = findViewById(R.id.mb_ttcv_xoaCongViec);

        maCongViec = getIntent().getIntExtra("MA_CONG_VIEC", -1);
        maNguoiDung = SessionManager.layMaNguoiDung(ThongTinCongViecActivity.this);
    }
    private void addEvents() {
        ib_ttcv_quayLai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        CongViecDAO congViecDAO = new CongViecDAO(ThongTinCongViecActivity.this);
        CongViec congViec = congViecDAO.layCongViecTheoMa(maCongViec, maNguoiDung);
        reloadThongTinCongViec(congViec);

        mb_ttcv_danhDauHoanThanh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Dialog dialog = new Dialog(ThongTinCongViecActivity.this);
                dialog.setContentView(R.layout.layout_dialog_danh_dau_hoan_thanh);

                TextView tv_dht_tenCongViec = dialog.findViewById(R.id.tv_dht_tenCongViec);
                TextView tv_dht_trangThai = dialog.findViewById(R.id.tv_dht_trangThai);
                Button b_dht_xacNhan = dialog.findViewById(R.id.b_dht_xacNhan);
                Button b_dht_huy = dialog.findViewById(R.id.b_dht_huy);

                tv_dht_tenCongViec.setText(congViec.getTenCongViec());
                tv_dht_trangThai.setText(
                        congViec.isQuaHan() ? TrangThai.QUA_HAN.getGiaTri() : congViec.getTrangThai()
                );
                if (Objects.equals(congViec.getTrangThai(), TrangThai.CHUA_THUC_HIEN.getGiaTri()) && !congViec.isQuaHan())
                    tv_dht_trangThai.setTextColor(getColor(R.color.blue_600));
                else if (Objects.equals(congViec.getTrangThai(), TrangThai.DANG_THUC_HIEN.getGiaTri()) && !congViec.isQuaHan())
                    tv_dht_trangThai.setTextColor(getColor(R.color.amber_600));
                else if (congViec.isQuaHan())
                    tv_dht_trangThai.setTextColor(getColor(R.color.red_600));

                b_dht_xacNhan.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", new Locale("vi", "VN"));
                        Calendar today = Calendar.getInstance();
                        today.set(Calendar.HOUR_OF_DAY, 0);
                        today.set(Calendar.MINUTE, 0);
                        today.set(Calendar.SECOND, 0);
                        today.set(Calendar.MILLISECOND, 0);

                        CongViecDAO congViecDAO = new CongViecDAO(ThongTinCongViecActivity.this);
                        CongViec cvHoanThanh = congViecDAO.layCongViecTheoMa(congViec.getMaCongViec(), SessionManager.layMaNguoiDung(ThongTinCongViecActivity.this));
                        cvHoanThanh.setTrangThai(TrangThai.DA_HOAN_THANH.getGiaTri());
                        cvHoanThanh.setNgayCapNhat(sdf.format(today.getTime()));

                        congViecDAO.capNhatCongViec(cvHoanThanh);
                        Toast.makeText(ThongTinCongViecActivity.this, "Cập nhật trạng thái thành công", Toast.LENGTH_SHORT).show();
                        dialog.cancel();

                        ThongTinCongViecActivity.this.reloadThongTinCongViec(cvHoanThanh);
                    }
                });

                b_dht_huy.setOnClickListener(new View.OnClickListener() {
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

        mb_ttcv_chinhSuaCongViec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(
                        new Intent(ThongTinCongViecActivity.this, SuaCongViecActivity.class)
                                .putExtra("MA_NGUOI_DUNG", maNguoiDung)
                                .putExtra("MA_CONG_VIEC", maCongViec)
                );
            }
        });

        mb_ttcv_xoaCongViec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Dialog dialog = new Dialog(ThongTinCongViecActivity.this);
                dialog.setContentView(R.layout.layout_dialog_xoa_cong_viec);

                TextView tv_xcv_tenCongViec = dialog.findViewById(R.id.tv_xcv_tenCongViec);
                TextView tv_xcv_trangThai = dialog.findViewById(R.id.tv_xcv_trangThai);
                Button b_xcv_xacNhan = dialog.findViewById(R.id.b_xcv_xacNhan);
                Button b_xcv_huy = dialog.findViewById(R.id.b_xcv_huy);

                tv_xcv_tenCongViec.setText(congViec.getTenCongViec());
                tv_xcv_trangThai.setText(
                        congViec.isQuaHan() ? "Quá hạn" : congViec.getTrangThai()
                );

                if (Objects.equals(congViec.getTrangThai(), TrangThai.CHUA_THUC_HIEN.getGiaTri()) && !congViec.isQuaHan())
                    tv_xcv_trangThai.setTextColor(getColor(R.color.blue_600));
                else if (Objects.equals(congViec.getTrangThai(), TrangThai.DANG_THUC_HIEN.getGiaTri()) && !congViec.isQuaHan())
                    tv_xcv_trangThai.setTextColor(getColor(R.color.amber_600));
                else if (Objects.equals(congViec.getTrangThai(), TrangThai.DA_HOAN_THANH.getGiaTri()) && !congViec.isQuaHan())
                    tv_xcv_trangThai.setTextColor(getColor(R.color.green_600));
                else if (congViec.isQuaHan())
                    tv_xcv_trangThai.setTextColor(getColor(R.color.red_600));

                b_xcv_xacNhan.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        CongViecDAO congViecDAO = new CongViecDAO(ThongTinCongViecActivity.this);
                        congViecDAO.xoaCongViec(congViec.getMaCongViec(), SessionManager.layMaNguoiDung(ThongTinCongViecActivity.this));
                        Toast.makeText(ThongTinCongViecActivity.this, "Xóa công việc thành công", Toast.LENGTH_SHORT).show();
                        dialog.cancel();
                        finish();
                    }
                });

                b_xcv_huy.setOnClickListener(new View.OnClickListener() {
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
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_thong_tin_cong_viec);

        addViews();
        addEvents();
    }

    @Override
    protected void onResume() {
        super.onResume();

        CongViecDAO congViecDAO = new CongViecDAO(ThongTinCongViecActivity.this);
        CongViec congViec = congViecDAO.layCongViecTheoMa(maCongViec, maNguoiDung);
        reloadThongTinCongViec(congViec);
    }

    private void reloadThongTinCongViec(CongViec congViec) {
        tv_ttcv_tenCongViec.setText(congViec.getTenCongViec());
        tv_ttcv_maCongViec.setText("Mã công việc: " + congViec.getMaCongViec());
        tv_ttcv_moTaCongViec.setText(congViec.getMoTa());
        tv_ttcv_ngayDenHan.setText(congViec.getNgayDenHan() == null ? "Không có ngày đến hạn" : congViec.getNgayDenHan());
        tv_ttcv_ngayTao.setText(congViec.getNgayTao());
        tv_ttcv_ngayCapNhatLanCuoi.setText(congViec.getNgayCapNhat());
        tv_ttcv_doUuTien.setText(congViec.getDoUuTien());
        tv_ttcv_trangThai.setText(congViec.getTrangThai());

        // Ẩn các nút tùy theo trạng thái của công việc
        if (Objects.equals(congViec.getTrangThai(), TrangThai.DA_HOAN_THANH.getGiaTri())) {
            mb_ttcv_danhDauHoanThanh.setVisibility(View.GONE);
            mb_ttcv_chinhSuaCongViec.setVisibility(View.GONE);
        }
        else if (congViec.isQuaHan()) {
            mb_ttcv_danhDauHoanThanh.setVisibility(View.GONE);
            mb_ttcv_chinhSuaCongViec.setVisibility(View.VISIBLE);
        }

        if (Objects.equals(congViec.getDoUuTien(), DoUuTien.THAP.getGiaTri())) {
            tv_ttcv_doUuTien.setTextColor(getColor(R.color.green_600));
            tv_ttcv_doUuTien.setBackgroundResource(R.drawable.card_rectangle_green);
        }
        else if (Objects.equals(congViec.getDoUuTien(), DoUuTien.TRUNG_BINH.getGiaTri())) {
            tv_ttcv_doUuTien.setTextColor(getColor(R.color.amber_600));
            tv_ttcv_doUuTien.setBackgroundResource(R.drawable.card_rectangle_amber);
        }
        else if (Objects.equals(congViec.getDoUuTien(), DoUuTien.CAO.getGiaTri())) {
            tv_ttcv_doUuTien.setTextColor(getColor(R.color.red_600));
            tv_ttcv_doUuTien.setBackgroundResource(R.drawable.card_rectangle_red);
        }

        if (Objects.equals(congViec.getTrangThai(), TrangThai.CHUA_THUC_HIEN.getGiaTri()) && !congViec.isQuaHan()) {
            tv_ttcv_trangThai.setTextColor(getColor(R.color.blue_600));
            tv_ttcv_trangThai.setBackgroundResource(R.drawable.card_rectangle_blue);
        }
        else if (Objects.equals(congViec.getTrangThai(), TrangThai.DANG_THUC_HIEN.getGiaTri()) && !congViec.isQuaHan()) {
            tv_ttcv_trangThai.setTextColor(getColor(R.color.amber_600));
            tv_ttcv_trangThai.setBackgroundResource(R.drawable.card_rectangle_amber);
        }
        else if (Objects.equals(congViec.getTrangThai(), TrangThai.DA_HOAN_THANH.getGiaTri()) && !congViec.isQuaHan()) {
            tv_ttcv_trangThai.setTextColor(getColor(R.color.green_600));
            tv_ttcv_trangThai.setBackgroundResource(R.drawable.card_rectangle_green);
        }
        else if (congViec.isQuaHan()) {
            tv_ttcv_trangThai.setText("Quá hạn");
            tv_ttcv_trangThai.setTextColor(getColor(R.color.red_600));
            tv_ttcv_trangThai.setBackgroundResource(R.drawable.card_rectangle_red);
        }
    }
}