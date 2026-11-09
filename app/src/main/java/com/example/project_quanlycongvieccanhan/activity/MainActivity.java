package com.example.project_quanlycongvieccanhan.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.project_quanlycongvieccanhan.R;
import com.example.project_quanlycongvieccanhan.adapter.CongViecAdapter;
import com.example.project_quanlycongvieccanhan.model.CongViec;
import com.example.project_quanlycongvieccanhan.model.TrangThai;
import com.example.project_quanlycongvieccanhan.sqlite.CongViecDAO;
import com.example.project_quanlycongvieccanhan.utility.SessionManager;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private static final int REQUEST_CODE_TAO_CONG_VIEC = 1458;

    TextView tv_tc_toDayDate, tv_tc_tongCongViec, tv_tc_chuaThucHien, tv_tc_daHoanThanh, tv_tc_dangThucHien, tv_tc_quaHan,
             tv_tc_khongCoCongViecSDH, tv_tc_khongCoCongViecGD;
    Button b_tc_themCongViec, mb_tc_trangChu, mb_tc_trangCongViec, mb_tc_trangCaiDat;
    ListView lv_tc_congViecSapDenHan, lv_tc_congViecGanDay;


    List<CongViec> listCongViecGanDay, listCongViecSapDenHan;
    CongViecAdapter congViecGanDayAdapter, congViecSapDenHanAdapter;

    // Lấy mã công việc từ giao diện đăng nhập, nếu không đăng nhập thì dùng user mặc định
    int maNguoiDung;

    private void addViews() {
        tv_tc_toDayDate = findViewById(R.id.tv_tc_toDayDate);
        tv_tc_tongCongViec = findViewById(R.id.tv_tc_tongCongViec);
        tv_tc_chuaThucHien = findViewById(R.id.tv_tc_chuaThucHien);
        tv_tc_daHoanThanh = findViewById(R.id.tv_tc_daHoanThanh);
        tv_tc_dangThucHien = findViewById(R.id.tv_tc_dangThucHien);
        tv_tc_quaHan = findViewById(R.id.tv_tc_quaHan);
        tv_tc_khongCoCongViecSDH = findViewById(R.id.tv_tc_khongCoCongViecSDH);
        tv_tc_khongCoCongViecGD = findViewById(R.id.tv_tc_khongCoCongViecGD);
        b_tc_themCongViec = findViewById(R.id.b_tc_themCongViec);
        mb_tc_trangChu = findViewById(R.id.mb_tc_trangChu);
        mb_tc_trangCongViec = findViewById(R.id.mb_tc_trangCongViec);
        mb_tc_trangCaiDat = findViewById(R.id.mb_tc_trangCaiDat);
        lv_tc_congViecSapDenHan = findViewById(R.id.lv_tc_congViecSapDenHan);
        lv_tc_congViecGanDay = findViewById(R.id.lv_tc_congViecGanDay);

        maNguoiDung = SessionManager.layMaNguoiDung(MainActivity.this);

        listCongViecGanDay = new ArrayList<CongViec>();
        listCongViecSapDenHan = new ArrayList<CongViec>();
        CongViecDAO congViecDAO = new CongViecDAO(MainActivity.this);

        listCongViecGanDay = congViecDAO.layCongViecGanDay(maNguoiDung);
        congViecGanDayAdapter = new CongViecAdapter(MainActivity.this, R.layout.layout_item_tc_cong_viec_gan_day, listCongViecGanDay);
        lv_tc_congViecGanDay.setAdapter(congViecGanDayAdapter);

        listCongViecSapDenHan = congViecDAO.layCongViecSapDenHan(maNguoiDung);
        congViecSapDenHanAdapter = new CongViecAdapter(MainActivity.this, R.layout.layout_item_tc_cong_viec_sap_den_han, listCongViecSapDenHan);
        lv_tc_congViecSapDenHan.setAdapter(congViecSapDenHanAdapter);
    }

    private void addEvents() {
        // Lấy ngày hôm nay hiển thị lên giao diện
        // 1. Lấy thời gian hiện tại
        Calendar calendar = Calendar.getInstance();
        // 2. Tạo SimpleDateFormat để chuyển đổi thời gian thành định dạng mong muốn theo tiếng Việt
        SimpleDateFormat sdf = new SimpleDateFormat(
                "EEEE, d 'tháng' M, yyyy", // ĐỊnh dạng
                new Locale("vi", "VN") // Thiết lập ngôn ngữ + lãnh thổ cho bộ định dạng (nếu không có thì mặc định sẽ lấy ngôn ngữ từ HĐH là tiếng Anh)
        );
        // 3. Định dạng lại ngày và xuất lên giao diện
        tv_tc_toDayDate.setText(sdf.format(calendar.getTime()));

        CongViecDAO congViecDAO = new CongViecDAO(MainActivity.this);
        reloadDuLieu();

        b_tc_themCongViec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(
                        new Intent(MainActivity.this, ThemCongViecActivity.class)
                );
            }
        });
        mb_tc_trangChu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Bạn hiện đang ở trang chủ!", Toast.LENGTH_SHORT).show();
            }
        });
        mb_tc_trangCongViec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Điều hướng đến giao diện xem công việc
                startActivity(
                        new Intent(MainActivity.this, CongViecActivity.class)
                );
            }
        });
        mb_tc_trangCaiDat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(
                        new Intent(MainActivity.this, CaiDatActivity.class)
                );
            }
        });
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        addViews();
        addEvents();
    }

    @Override
    protected void onResume() {
        super.onResume();

        reloadDuLieu();
    }

    private void reloadDuLieu() {
        CongViecDAO congViecDAO = new CongViecDAO(MainActivity.this);
        maNguoiDung = SessionManager.layMaNguoiDung(MainActivity.this);

        listCongViecSapDenHan.clear();
        listCongViecGanDay.clear();

        listCongViecSapDenHan.addAll(congViecDAO.layCongViecSapDenHan(maNguoiDung));
        listCongViecGanDay.addAll(congViecDAO.layCongViecGanDay(maNguoiDung));

        congViecSapDenHanAdapter.notifyDataSetChanged();
        congViecGanDayAdapter.notifyDataSetChanged();

        // Cập nhật lại các con số thống kê tổng, chưa thực hiện, quá hạn...
        tv_tc_tongCongViec.setText(String.valueOf(congViecDAO.demTongCongViec(maNguoiDung)));
        tv_tc_chuaThucHien.setText(String.valueOf(congViecDAO.demCongViecTheoTrangThai(TrangThai.CHUA_THUC_HIEN.getGiaTri(), maNguoiDung)));
        tv_tc_daHoanThanh.setText(String.valueOf(congViecDAO.demCongViecTheoTrangThai(TrangThai.DA_HOAN_THANH.getGiaTri(), maNguoiDung)));
        tv_tc_dangThucHien.setText(String.valueOf(congViecDAO.demCongViecTheoTrangThai(TrangThai.DANG_THUC_HIEN.getGiaTri(), maNguoiDung)));
        tv_tc_quaHan.setText(String.valueOf(congViecDAO.demCongViecTheoTrangThai(TrangThai.QUA_HAN.getGiaTri(), maNguoiDung)));

        // Cập nhật hiển thị ẩn/hiện TextView thông báo trống
        if (listCongViecSapDenHan.isEmpty()) {
            lv_tc_congViecSapDenHan.setVisibility(View.GONE);
            tv_tc_khongCoCongViecSDH.setVisibility(View.VISIBLE);
        } else {
            lv_tc_congViecSapDenHan.setVisibility(View.VISIBLE);
            tv_tc_khongCoCongViecSDH.setVisibility(View.GONE);
        }
        if (listCongViecGanDay.isEmpty()) {
            lv_tc_congViecGanDay.setVisibility(View.GONE);
            tv_tc_khongCoCongViecGD.setVisibility(View.VISIBLE);
        } else {
            lv_tc_congViecGanDay.setVisibility(View.VISIBLE);
            tv_tc_khongCoCongViecGD.setVisibility(View.GONE);
        }
    }}