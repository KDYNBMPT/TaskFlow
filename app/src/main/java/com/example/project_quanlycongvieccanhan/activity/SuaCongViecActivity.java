package com.example.project_quanlycongvieccanhan.activity;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.DatePicker;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.example.project_quanlycongvieccanhan.R;
import com.example.project_quanlycongvieccanhan.model.CongViec;
import com.example.project_quanlycongvieccanhan.model.DoUuTien;
import com.example.project_quanlycongvieccanhan.model.TrangThai;
import com.example.project_quanlycongvieccanhan.sqlite.CongViecDAO;
import com.example.project_quanlycongvieccanhan.utility.SessionManager;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;

public class SuaCongViecActivity extends AppCompatActivity {
    ImageButton ib_scv_quayLai;
    TextInputLayout til_scv_tenCongViec;
    TextInputEditText tiet_scv_tenCongViec, tiet_scv_moTaCongViec;
    RadioGroup rg_scv_mucDoUuTien;
    RadioButton rb_scv_uuTienThap, rb_scv_uuTienTrungBinh, rb_scv_uuTienCao;
    Spinner spn_scv_trangThaiCongViec;
    CheckBox cb_scv_khongCoThoiHan;
    DatePicker dpk_scv_chonNgayDenHan;
    Button b_scv_luuCongViec, b_scv_huyThemCongViec;

    ArrayAdapter<String> adapter_scv_trangThaiCongViec;

    int maNguoiDung, maCongViec;


    private void addViews() {
        ib_scv_quayLai = findViewById(R.id.ib_scv_quayLai);
        til_scv_tenCongViec = findViewById(R.id.til_scv_tenCongViec);
        tiet_scv_tenCongViec = findViewById(R.id.tiet_scv_tenCongViec);
        tiet_scv_moTaCongViec = findViewById(R.id.tiet_scv_moTaCongViec);
        rg_scv_mucDoUuTien = findViewById(R.id.rg_scv_mucDoUuTien);
        rb_scv_uuTienThap = findViewById(R.id.rb_scv_uuTienThap);
        rb_scv_uuTienTrungBinh = findViewById(R.id.rb_scv_uuTienTrungBinh);
        rb_scv_uuTienCao = findViewById(R.id.rb_scv_uuTienCao);
        spn_scv_trangThaiCongViec = findViewById(R.id.spn_scv_trangThaiCongViec);
        cb_scv_khongCoThoiHan = findViewById(R.id.cb_scv_khongCoThoiHan);
        dpk_scv_chonNgayDenHan = findViewById(R.id.dpk_scv_chonNgayDenHan);
        b_scv_luuCongViec = findViewById(R.id.b_scv_luuCongViec);
        b_scv_huyThemCongViec = findViewById(R.id.b_scv_huyThemCongViec);

        maCongViec = getIntent().getIntExtra("MA_CONG_VIEC", -1);
        maNguoiDung = SessionManager.layMaNguoiDung(SuaCongViecActivity.this);

        adapter_scv_trangThaiCongViec = new ArrayAdapter<String>(SuaCongViecActivity.this, android.R.layout.simple_spinner_item);
        adapter_scv_trangThaiCongViec.add(TrangThai.CHUA_THUC_HIEN.getGiaTri());
        adapter_scv_trangThaiCongViec.add(TrangThai.DANG_THUC_HIEN.getGiaTri());
        adapter_scv_trangThaiCongViec.add(TrangThai.DA_HOAN_THANH.getGiaTri());
        adapter_scv_trangThaiCongViec.setDropDownViewResource(android.R.layout.simple_list_item_single_choice);
        spn_scv_trangThaiCongViec.setAdapter(adapter_scv_trangThaiCongViec);
    }

    private void addEvents() {
        CongViecDAO congViecDAO = new CongViecDAO(SuaCongViecActivity.this);
        CongViec congViec = congViecDAO.layCongViecTheoMa(maCongViec, maNguoiDung);

        tiet_scv_tenCongViec.setText(congViec.getTenCongViec());
        tiet_scv_moTaCongViec.setText(congViec.getMoTa());

        if (Objects.equals(congViec.getDoUuTien(), DoUuTien.THAP.getGiaTri())) {
            rb_scv_uuTienThap.setChecked(true);
            rb_scv_uuTienThap.setTextColor(getColor(R.color.green_200));
            rb_scv_uuTienTrungBinh.setTextColor(getColor(R.color.amber_600));
            rb_scv_uuTienCao.setTextColor(getColor(R.color.red_600));
        }
        else if (Objects.equals(congViec.getDoUuTien(), DoUuTien.TRUNG_BINH.getGiaTri())) {
            rb_scv_uuTienTrungBinh.setChecked(true);
            rb_scv_uuTienThap.setTextColor(getColor(R.color.green_600));
            rb_scv_uuTienTrungBinh.setTextColor(getColor(R.color.amber_200));
            rb_scv_uuTienCao.setTextColor(getColor(R.color.red_600));
        }
        else if (Objects.equals(congViec.getDoUuTien(), DoUuTien.CAO.getGiaTri())) {
            rb_scv_uuTienCao.setChecked(true);
            rb_scv_uuTienThap.setTextColor(getColor(R.color.green_600));
            rb_scv_uuTienTrungBinh.setTextColor(getColor(R.color.amber_600));
            rb_scv_uuTienCao.setTextColor(getColor(R.color.red_200));
        }

        if (Objects.equals(congViec.getTrangThai(), TrangThai.CHUA_THUC_HIEN.getGiaTri())) {
            spn_scv_trangThaiCongViec.setSelection(0);
        }
        else if (Objects.equals(congViec.getTrangThai(), TrangThai.DANG_THUC_HIEN.getGiaTri())) {
            spn_scv_trangThaiCongViec.setSelection(1);
        }

        if (Objects.equals(congViec.getNgayDenHan(), null)) {
            // NgayDenHan == null -> không có ngày đến hạn
            cb_scv_khongCoThoiHan.setChecked(true);
            cb_scv_khongCoThoiHan.setButtonTintList(ColorStateList.valueOf(getColor(R.color.blue_600)));
            dpk_scv_chonNgayDenHan.setVisibility(View.GONE);
        }
        else {
            cb_scv_khongCoThoiHan.setChecked(false);
            cb_scv_khongCoThoiHan.setButtonTintList(ColorStateList.valueOf(getColor(R.color.black)));
            dpk_scv_chonNgayDenHan.setVisibility(View.VISIBLE);

            String[] date = congViec.getNgayDenHan().split("-");
            int nam = Integer.parseInt(date[0]);
            int thang = Integer.parseInt(date[1]) - 1;
            int ngay = Integer.parseInt(date[2]);

            Calendar calendar = Calendar.getInstance();
            calendar.set(nam, thang, ngay);
            dpk_scv_chonNgayDenHan.updateDate(
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
            );

        }

        ib_scv_quayLai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        b_scv_huyThemCongViec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        rg_scv_mucDoUuTien.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                if (checkedId == R.id.rb_scv_uuTienThap) {
                    rb_scv_uuTienThap.setTextColor(getColor(R.color.green_200));
                    rb_scv_uuTienTrungBinh.setTextColor(getColor(R.color.amber_600));
                    rb_scv_uuTienCao.setTextColor(getColor(R.color.red_600));
                }
                else if (checkedId == R.id.rb_scv_uuTienTrungBinh) {
                    rb_scv_uuTienThap.setTextColor(getColor(R.color.green_600));
                    rb_scv_uuTienTrungBinh.setTextColor(getColor(R.color.amber_200));
                    rb_scv_uuTienCao.setTextColor(getColor(R.color.red_600));
                }
                else {
                    rb_scv_uuTienThap.setTextColor(getColor(R.color.green_600));
                    rb_scv_uuTienTrungBinh.setTextColor(getColor(R.color.amber_600));
                    rb_scv_uuTienCao.setTextColor(getColor(R.color.red_200));
                }
            }
        });
        cb_scv_khongCoThoiHan.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if (cb_scv_khongCoThoiHan.isChecked()) {
                    cb_scv_khongCoThoiHan.setButtonTintList(ColorStateList.valueOf(getColor(R.color.blue_600)));
                    dpk_scv_chonNgayDenHan.setVisibility(View.GONE);
                } else {
                    cb_scv_khongCoThoiHan.setButtonTintList(ColorStateList.valueOf(getColor(R.color.black)));
                    dpk_scv_chonNgayDenHan.setVisibility(View.VISIBLE);
                }
            }
        });

        b_scv_luuCongViec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String doUuTien, ngayDenHan;

                if (tiet_scv_tenCongViec.getText().toString().isBlank()) {
                    til_scv_tenCongViec.setError("Tên công việc không được để trống");
                    return;
                }

                if (rb_scv_uuTienThap.isChecked()) {
                    doUuTien = DoUuTien.THAP.getGiaTri();
                } else if (rb_scv_uuTienTrungBinh.isChecked()) {
                    doUuTien = DoUuTien.TRUNG_BINH.getGiaTri();
                } else if (rb_scv_uuTienCao.isChecked()) {
                    doUuTien = DoUuTien.CAO.getGiaTri();
                } else {
                    doUuTien = congViec.getDoUuTien();
                }

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", new Locale("vi", "VN"));

                if (!cb_scv_khongCoThoiHan.isChecked()) {
                    Calendar dpkDate = Calendar.getInstance();
                    dpkDate.set(
                            dpk_scv_chonNgayDenHan.getYear(),
                            dpk_scv_chonNgayDenHan.getMonth(),
                            dpk_scv_chonNgayDenHan.getDayOfMonth()
                    );
                    dpkDate.set(Calendar.HOUR_OF_DAY, 0);
                    dpkDate.set(Calendar.MINUTE, 0);
                    dpkDate.set(Calendar.SECOND, 0);
                    dpkDate.set(Calendar.MILLISECOND, 0);

                    ngayDenHan = sdf.format(dpkDate.getTime());
                } else {
                    ngayDenHan = null;
                }

                Calendar ngayCapNhat = Calendar.getInstance();
                ngayCapNhat.set(Calendar.HOUR_OF_DAY, 0);
                ngayCapNhat.set(Calendar.MINUTE, 0);
                ngayCapNhat.set(Calendar.SECOND, 0);
                ngayCapNhat.set(Calendar.MILLISECOND, 0);

                CongViec congViecSua = new CongViec(
                        congViec.getMaCongViec(),
                        tiet_scv_tenCongViec.getText().toString(),
                        tiet_scv_moTaCongViec.getText().toString(),
                        doUuTien,
                        spn_scv_trangThaiCongViec.getSelectedItem().toString(),
                        ngayDenHan,
                        sdf.format(ngayCapNhat.getTime()),
                        maNguoiDung
                );

                congViecDAO.capNhatCongViec(congViecSua);
                Toast.makeText(SuaCongViecActivity.this, "Sửa công việc thành công.", Toast.LENGTH_LONG).show();
                finish();
            }
        });
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_sua_cong_viec);

        addViews();
        addEvents();
    }
}