package com.example.project_quanlycongvieccanhan.activity;

import android.content.Intent;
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

public class ThemCongViecActivity extends AppCompatActivity {
    String moTa, doUuTien, ngayDenHan;
    // Lấy mã công việc từ giao diện đăng nhập, nếu không đăng nhập thì dùng user mặc định
    int maNguoiDung;

    ImageButton ib_tcv_quayLai;
    TextInputLayout til_tcv_tenCongViec;
    TextInputEditText tiet_tcv_tenCongViec, tiet_tcv_moTaCongViec;
    RadioGroup rg_tcv_mucDoUuTien;
    RadioButton rb_tcv_uuTienThap, rb_tcv_uuTienTrungBinh, rb_tcv_uuTienCao;
    Spinner spn_tcv_trangThaiCongViec;
    CheckBox cb_tcv_khongCoThoiHan;
    DatePicker dpk_tcv_chonNgayDenHan;
    Button b_tcv_luuCongViec, b_tcv_huyThemCongViec;

    ArrayAdapter<String> adapter_tcv_trangThaiCongViec;

    private void addViews() {
        ib_tcv_quayLai = findViewById(R.id.ib_tcv_quayLai);
        til_tcv_tenCongViec = findViewById(R.id.til_tcv_tenCongViec);
        tiet_tcv_tenCongViec = findViewById(R.id.tiet_tcv_tenCongViec);
        tiet_tcv_moTaCongViec = findViewById(R.id.tiet_tcv_moTaCongViec);
        rg_tcv_mucDoUuTien = findViewById(R.id.rg_tcv_mucDoUuTien);
        rb_tcv_uuTienThap = findViewById(R.id.rb_tcv_uuTienThap);
        rb_tcv_uuTienTrungBinh = findViewById(R.id.rb_tcv_uuTienTrungBinh);
        rb_tcv_uuTienCao = findViewById(R.id.rb_tcv_uuTienCao);
        spn_tcv_trangThaiCongViec = findViewById(R.id.spn_tcv_trangThaiCongViec);
        cb_tcv_khongCoThoiHan = findViewById(R.id.cb_tcv_khongCoThoiHan);
        dpk_tcv_chonNgayDenHan = findViewById(R.id.dpk_tcv_chonNgayDenHan);
        b_tcv_luuCongViec = findViewById(R.id.b_tcv_luuCongViec);
        b_tcv_huyThemCongViec = findViewById(R.id.b_tcv_huyThemCongViec);

        maNguoiDung = SessionManager.layMaNguoiDung(ThemCongViecActivity.this);

        adapter_tcv_trangThaiCongViec = new ArrayAdapter<String>(ThemCongViecActivity.this, android.R.layout.simple_spinner_item);
        adapter_tcv_trangThaiCongViec.add(TrangThai.CHUA_THUC_HIEN.getGiaTri());
        adapter_tcv_trangThaiCongViec.add(TrangThai.DANG_THUC_HIEN.getGiaTri());
        adapter_tcv_trangThaiCongViec.setDropDownViewResource(android.R.layout.simple_list_item_single_choice);
        spn_tcv_trangThaiCongViec.setAdapter(adapter_tcv_trangThaiCongViec);
    }

    private void addEvents() {
        Calendar today = Calendar.getInstance();
        today.set(Calendar.HOUR_OF_DAY, 0);
        today.set(Calendar.MINUTE, 0);
        today.set(Calendar.SECOND, 0);
        today.set(Calendar.MILLISECOND, 0);

        dpk_tcv_chonNgayDenHan.setMinDate(today.getTimeInMillis());

        ib_tcv_quayLai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        b_tcv_huyThemCongViec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        rg_tcv_mucDoUuTien.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
                if (checkedId == R.id.rb_tcv_uuTienThap) {
                    rb_tcv_uuTienThap.setTextColor(getColor(R.color.green_200));
                    rb_tcv_uuTienTrungBinh.setTextColor(getColor(R.color.amber_600));
                    rb_tcv_uuTienCao.setTextColor(getColor(R.color.red_600));
                } else if (checkedId == R.id.rb_tcv_uuTienTrungBinh) {
                    rb_tcv_uuTienThap.setTextColor(getColor(R.color.green_600));
                    rb_tcv_uuTienTrungBinh.setTextColor(getColor(R.color.amber_200));
                    rb_tcv_uuTienCao.setTextColor(getColor(R.color.red_600));
                } else {
                    rb_tcv_uuTienThap.setTextColor(getColor(R.color.green_600));
                    rb_tcv_uuTienTrungBinh.setTextColor(getColor(R.color.amber_600));
                    rb_tcv_uuTienCao.setTextColor(getColor(R.color.red_200));
                }
            }
        });
        cb_tcv_khongCoThoiHan.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if (cb_tcv_khongCoThoiHan.isChecked()) {
                    cb_tcv_khongCoThoiHan.setButtonTintList(ColorStateList.valueOf(getColor(R.color.blue_600)));
                    dpk_tcv_chonNgayDenHan.setVisibility(View.GONE);
                } else {
                    cb_tcv_khongCoThoiHan.setButtonTintList(ColorStateList.valueOf(getColor(R.color.black)));
                    dpk_tcv_chonNgayDenHan.setVisibility(View.VISIBLE);
                }
            }
        });

        b_tcv_luuCongViec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (tiet_tcv_tenCongViec.getText().toString().isBlank()) {
                    til_tcv_tenCongViec.setError("Tên công việc không được để trống");
                    return;
                }

                moTa = (tiet_tcv_moTaCongViec.getText().toString().isBlank()) ? null : tiet_tcv_moTaCongViec.getText().toString();

                if (rb_tcv_uuTienThap.isChecked()) {
                    doUuTien = DoUuTien.THAP.getGiaTri();
                } else if (rb_tcv_uuTienTrungBinh.isChecked()) {
                    doUuTien = DoUuTien.TRUNG_BINH.getGiaTri();
                } else if (rb_tcv_uuTienCao.isChecked()) {
                    doUuTien = DoUuTien.CAO.getGiaTri();
                } else {
                    doUuTien = DoUuTien.TRUNG_BINH.getGiaTri(); // Mặc định nếu không chọn thì độ ưu tiên sẽ là trung bình
                }

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", new Locale("vi", "VN"));
                if (!cb_tcv_khongCoThoiHan.isChecked()) {
                    Calendar dpkDate = Calendar.getInstance();
                    dpkDate.set(
                            dpk_tcv_chonNgayDenHan.getYear(),
                            dpk_tcv_chonNgayDenHan.getMonth(),
                            dpk_tcv_chonNgayDenHan.getDayOfMonth()
                    );
                    dpkDate.set(Calendar.HOUR_OF_DAY, 0);
                    dpkDate.set(Calendar.MINUTE, 0);
                    dpkDate.set(Calendar.SECOND, 0);
                    dpkDate.set(Calendar.MILLISECOND, 0);

                    ngayDenHan = sdf.format(dpkDate.getTime());
                } else {
                    ngayDenHan = null;
                }

                CongViec congViec = new CongViec(
                        tiet_tcv_tenCongViec.getText().toString(),
                        moTa, doUuTien,
                        spn_tcv_trangThaiCongViec.getSelectedItem().toString(),
                        sdf.format(today.getTime()),
                        ngayDenHan,
                        sdf.format(today.getTime()),
                        maNguoiDung
                );
                CongViecDAO congViecDAO = new CongViecDAO(ThemCongViecActivity.this);
                congViecDAO.themCongViec(congViec);

                Toast.makeText(ThemCongViecActivity.this, "Thêm công việc thành công.", Toast.LENGTH_LONG).show();
                setResult(RESULT_OK, new Intent());
                finish();
            }
        });
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_them_cong_viec);

        addViews();
        addEvents();
    }
}