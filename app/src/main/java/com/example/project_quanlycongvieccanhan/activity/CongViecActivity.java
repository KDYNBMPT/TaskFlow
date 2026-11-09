package com.example.project_quanlycongvieccanhan.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.example.project_quanlycongvieccanhan.R;
import com.example.project_quanlycongvieccanhan.adapter.CongViecAdapter;
import com.example.project_quanlycongvieccanhan.model.CongViec;
import com.example.project_quanlycongvieccanhan.model.TrangThai;
import com.example.project_quanlycongvieccanhan.sqlite.CongViecDAO;
import com.example.project_quanlycongvieccanhan.utility.SessionManager;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class CongViecActivity extends AppCompatActivity {
    private static final int REQUEST_CODE_TAO_CONG_VIEC = 1458;
    ImageButton ib_cv_themCongViec;
    TextInputEditText tiet_timKiemCongViec;
    TextView tv_tongCongViec, tv_cv_khongCoCongViec;
    ListView lv_cv_danhSachCongViec;
    Button mb_cv_trangChu, mb_cv_trangCongViec, mb_cv_trangCaiDat;
    RadioGroup rg_cv_locTrangThai;
    RadioButton rb_cv_phanLoaiTatCa, rb_cv_phanLoaiChuaThucHien, rb_cv_phanLoaiDangThucHien,
                rb_cv_phanLoaiDaHoanThanh, rb_cv_phanLoaiQuaHan;

    List<CongViec> listCongViec;
    CongViecAdapter congViecAdapter;


    int maNguoiDung;


    private void addViews() {
        ib_cv_themCongViec = findViewById(R.id.ib_cv_themCongViec);
        tiet_timKiemCongViec = findViewById(R.id.tiet_cv_timKiemCongViec);
        tv_tongCongViec = findViewById(R.id.tv_cv_tongCongViec);
        rg_cv_locTrangThai = findViewById(R.id.rg_cv_locTrangThai);
        rb_cv_phanLoaiTatCa =findViewById(R.id.rb_cv_phanLoaiTatCa);
        rb_cv_phanLoaiChuaThucHien = findViewById(R.id.rb_cv_phanLoaiChuaThucHien);
        rb_cv_phanLoaiDangThucHien = findViewById(R.id.rb_cv_phanLoaiDangThucHien);
        rb_cv_phanLoaiDaHoanThanh = findViewById(R.id.rb_cv_phanLoaiDaHoanThanh);
        rb_cv_phanLoaiQuaHan = findViewById(R.id.rb_cv_phanLoaiQuaHan);
        mb_cv_trangChu = findViewById(R.id.mb_cv_trangChu);
        mb_cv_trangCongViec = findViewById(R.id.mb_cv_trangCongViec);
        mb_cv_trangCaiDat = findViewById(R.id.mb_cv_trangCaiDat);
        lv_cv_danhSachCongViec = findViewById(R.id.lv_cv_danhSachCongViec);
        tv_cv_khongCoCongViec = findViewById(R.id.tv_cv_khongCoCongViec);

        maNguoiDung = SessionManager.layMaNguoiDung(CongViecActivity.this);

        listCongViec = new ArrayList<CongViec>();
        CongViecDAO congViecDAO = new CongViecDAO(this);

        listCongViec = congViecDAO.layTatCaCongViec(maNguoiDung);
        congViecAdapter = new CongViecAdapter(
                CongViecActivity.this, R.layout.layout_item_cv_danh_sach_cong_viec, listCongViec
        );
        lv_cv_danhSachCongViec.setAdapter(congViecAdapter);
    }

    private void addEvents() {
        CongViecDAO congViecDAO = new CongViecDAO(CongViecActivity.this);
        tv_tongCongViec.setText(congViecDAO.demTongCongViec(maNguoiDung) + " công việc");

        ib_cv_themCongViec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(
                        new Intent(CongViecActivity.this, ThemCongViecActivity.class)
                                .putExtra("MA_NGUOI_DUNG", maNguoiDung)
                );
            }
        });

        tiet_timKiemCongViec.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {}

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                rb_cv_phanLoaiTatCa.setChecked(true);
                listCongViec.clear();
                listCongViec.addAll(
                        congViecDAO.timKiemCongViec(tiet_timKiemCongViec.getText().toString(), maNguoiDung)
                );
                congViecAdapter.notifyDataSetChanged();

                showOrHideListView();
            }
        });

        rg_cv_locTrangThai.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                if (checkedId == R.id.rb_cv_phanLoaiTatCa) {
                    listCongViec.clear();
                    listCongViec.addAll(congViecDAO.layTatCaCongViec(maNguoiDung));
                    congViecAdapter.notifyDataSetChanged();

                    showOrHideListView();
                    changeRadioButtonColor(checkedId);
                }
                else if (checkedId == R.id.rb_cv_phanLoaiChuaThucHien) {
                    listCongViec.clear();
                    listCongViec.addAll(congViecDAO.locCongViecTheoTrangThai(
                            TrangThai.CHUA_THUC_HIEN.getGiaTri(), maNguoiDung)
                    );
                    congViecAdapter.notifyDataSetChanged();

                    showOrHideListView();
                    changeRadioButtonColor(checkedId);
                }
                else if (checkedId == R.id.rb_cv_phanLoaiDangThucHien) {
                    listCongViec.clear();
                    listCongViec.addAll(congViecDAO.locCongViecTheoTrangThai(
                            TrangThai.DANG_THUC_HIEN.getGiaTri(), maNguoiDung)
                    );
                    congViecAdapter.notifyDataSetChanged();

                    showOrHideListView();
                    changeRadioButtonColor(checkedId);
                }
                else if (checkedId == R.id.rb_cv_phanLoaiDaHoanThanh) {
                    listCongViec.clear();
                    listCongViec.addAll(congViecDAO.locCongViecTheoTrangThai(
                            TrangThai.DA_HOAN_THANH.getGiaTri(), maNguoiDung)
                    );
                    congViecAdapter.notifyDataSetChanged();

                    showOrHideListView();
                    changeRadioButtonColor(checkedId);
                }
                else if (checkedId == R.id.rb_cv_phanLoaiQuaHan) {
                    listCongViec.clear();
                    listCongViec.addAll(congViecDAO.locCongViecTheoTrangThai(
                            TrangThai.QUA_HAN.getGiaTri(), maNguoiDung)
                    );
                    congViecAdapter.notifyDataSetChanged();

                    showOrHideListView();
                    changeRadioButtonColor(checkedId);
                }
            }
        });

        mb_cv_trangChu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(
                        new Intent(CongViecActivity.this, MainActivity.class)
                );
                finish();
            }
        });
        mb_cv_trangCongViec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(CongViecActivity.this, "Bạn hiện đang ở trang xem các công việc", Toast.LENGTH_SHORT).show();
            }
        });
        mb_cv_trangCaiDat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(
                        new Intent(CongViecActivity.this, CaiDatActivity.class)
                );
                finish();
            }
        });
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_cong_viec);

        addViews();
        addEvents();
    }

    @Override
    protected void onResume() {
        super.onResume();

        reloadCongViec();
    }

    public void reloadCongViec() {
        CongViecDAO congViecDAO = new CongViecDAO(CongViecActivity.this);

        listCongViec.clear();
        listCongViec.addAll(congViecDAO.layTatCaCongViec(maNguoiDung));
        congViecAdapter.notifyDataSetChanged();

        showOrHideListView();

        tv_tongCongViec.setText(congViecDAO.demTongCongViec(maNguoiDung) + " công việc");

    }

    private void showOrHideListView() {
        if (listCongViec.isEmpty()) {
            lv_cv_danhSachCongViec.setVisibility(View.GONE);
            tv_cv_khongCoCongViec.setVisibility(View.VISIBLE);
        }
        else {
            lv_cv_danhSachCongViec.setVisibility(View.VISIBLE);
            tv_cv_khongCoCongViec.setVisibility(View.GONE);
        }
    }

    private void changeRadioButtonColor(int checkedId) {
        if (checkedId == R.id.rb_cv_phanLoaiTatCa) {
            rb_cv_phanLoaiTatCa.setTextColor(getColor(R.color.blue_50));
            rb_cv_phanLoaiChuaThucHien.setTextColor(getColor(R.color.blue_600));
            rb_cv_phanLoaiDangThucHien.setTextColor(getColor(R.color.amber_600));
            rb_cv_phanLoaiDaHoanThanh.setTextColor(getColor(R.color.green_600));
            rb_cv_phanLoaiQuaHan.setTextColor(getColor(R.color.red_600));
        }
        else if (checkedId == R.id.rb_cv_phanLoaiChuaThucHien) {
            rb_cv_phanLoaiTatCa.setTextColor(getColor(R.color.blue_600));
            rb_cv_phanLoaiChuaThucHien.setTextColor(getColor(R.color.blue_50));
            rb_cv_phanLoaiDangThucHien.setTextColor(getColor(R.color.amber_600));
            rb_cv_phanLoaiDaHoanThanh.setTextColor(getColor(R.color.green_600));
            rb_cv_phanLoaiQuaHan.setTextColor(getColor(R.color.red_600));
        }
        else if (checkedId == R.id.rb_cv_phanLoaiDangThucHien) {
            rb_cv_phanLoaiTatCa.setTextColor(getColor(R.color.blue_600));
            rb_cv_phanLoaiChuaThucHien.setTextColor(getColor(R.color.blue_600));
            rb_cv_phanLoaiDangThucHien.setTextColor(getColor(R.color.amber_50));
            rb_cv_phanLoaiDaHoanThanh.setTextColor(getColor(R.color.green_600));
            rb_cv_phanLoaiQuaHan.setTextColor(getColor(R.color.red_600));
        }
        else if (checkedId == R.id.rb_cv_phanLoaiDaHoanThanh) {
            rb_cv_phanLoaiTatCa.setTextColor(getColor(R.color.blue_600));
            rb_cv_phanLoaiChuaThucHien.setTextColor(getColor(R.color.blue_600));
            rb_cv_phanLoaiDangThucHien.setTextColor(getColor(R.color.amber_600));
            rb_cv_phanLoaiDaHoanThanh.setTextColor(getColor(R.color.green_50));
            rb_cv_phanLoaiQuaHan.setTextColor(getColor(R.color.red_600));
        }
        else if (checkedId == R.id.rb_cv_phanLoaiQuaHan) {
            rb_cv_phanLoaiTatCa.setTextColor(getColor(R.color.blue_600));
            rb_cv_phanLoaiChuaThucHien.setTextColor(getColor(R.color.blue_600));
            rb_cv_phanLoaiDangThucHien.setTextColor(getColor(R.color.amber_600));
            rb_cv_phanLoaiDaHoanThanh.setTextColor(getColor(R.color.green_600));
            rb_cv_phanLoaiQuaHan.setTextColor(getColor(R.color.red_50));
        }
    }
}