package com.example.project_quanlycongvieccanhan.adapter;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.content.res.ColorStateList;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.core.widget.ImageViewCompat;

import com.example.project_quanlycongvieccanhan.R;
import com.example.project_quanlycongvieccanhan.activity.CongViecActivity;
import com.example.project_quanlycongvieccanhan.activity.SuaCongViecActivity;
import com.example.project_quanlycongvieccanhan.activity.ThongTinCongViecActivity;
import com.example.project_quanlycongvieccanhan.model.CongViec;
import com.example.project_quanlycongvieccanhan.model.DoUuTien;
import com.example.project_quanlycongvieccanhan.model.TrangThai;
import com.example.project_quanlycongvieccanhan.sqlite.CongViecDAO;
import com.example.project_quanlycongvieccanhan.utility.SessionManager;
import com.google.android.material.button.MaterialButton;

import org.w3c.dom.Text;

import java.util.List;
import java.util.Objects;

public class CongViecAdapter extends ArrayAdapter<CongViec> {
    Activity context;
    int resource;
    List<CongViec> objects;

    public CongViecAdapter(@NonNull Activity context, int resource, @NonNull List<CongViec> objects) {
        super(context, resource, objects);
        this.objects = objects;
        this.context = context;
        this.resource = resource;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // Lấy công việc tại vị trí position
        CongViec congViec = getItem(position);
        View view = convertView;
        if (view == null) {
            // Tạo view
            LayoutInflater inflater = this.context.getLayoutInflater();
            view = inflater.inflate(this.resource, null);
        }

        if (resource == R.layout.layout_item_tc_cong_viec_gan_day) {
            ImageView iv_trangThai = view.findViewById(R.id.iv_licvgd_trangThai);
            TextView tv_tenCongViec = view.findViewById(R.id.tv_licvgd_tenCongViec);
            TextView tv_trangThai = view.findViewById(R.id.tv_licvgd_trangThai);

            tv_tenCongViec.setText(congViec.getTenCongViec());
            tv_trangThai.setText(congViec.getTrangThai());
            iv_trangThai.setImageResource(R.drawable.ic_circle_fill);

            if (Objects.equals(congViec.getTrangThai(), TrangThai.CHUA_THUC_HIEN.getGiaTri()) && !congViec.isQuaHan()) {
                tv_trangThai.setTextColor(context.getColor(R.color.blue_600));
                // Đặc màu cho ImageView
                ImageViewCompat.setImageTintList(iv_trangThai, ColorStateList.valueOf(context.getColor(R.color.blue_600)));
            }
            else if (Objects.equals(congViec.getTrangThai(), TrangThai.DANG_THUC_HIEN.getGiaTri()) && !congViec.isQuaHan()) {
                tv_trangThai.setTextColor(context.getColor(R.color.amber_600));
                ImageViewCompat.setImageTintList(iv_trangThai, ColorStateList.valueOf(context.getColor(R.color.amber_600)));
            }
            else if (Objects.equals(congViec.getTrangThai(), TrangThai.DA_HOAN_THANH.getGiaTri()) && !congViec.isQuaHan()) {
                tv_trangThai.setTextColor(context.getColor(R.color.green_600));
                ImageViewCompat.setImageTintList(iv_trangThai, ColorStateList.valueOf(context.getColor(R.color.green_600)));
            }
            else {
                tv_trangThai.setText(TrangThai.QUA_HAN.getGiaTri());
                tv_trangThai.setTextColor(context.getColor(R.color.red_600));
                ImageViewCompat.setImageTintList(iv_trangThai, ColorStateList.valueOf(context.getColor(R.color.red_600)));
            }
        }

        else if (resource == R.layout.layout_item_tc_cong_viec_sap_den_han) {
            TextView tv_tenCongViec = view.findViewById(R.id.tv_lisdh_tenCongViec);
            TextView tv_thoiHan = view.findViewById(R.id.tv_lisdh_thoiHan);
            TextView tv_doUuTien = view.findViewById(R.id.tv_lisdh_doUuTien);

            tv_tenCongViec.setText(congViec.getTenCongViec());
            tv_thoiHan.setText("Hạn: " + (congViec.getNgayDenHan() == null ? "Không có ngày đến hạn" : congViec.getNgayDenHan()));
            tv_doUuTien.setText(congViec.getDoUuTien());
            if (Objects.equals(congViec.getDoUuTien(), DoUuTien.THAP.getGiaTri())) {
                tv_doUuTien.setTextColor(context.getColor(R.color.green_600));
            }
            else if (Objects.equals(congViec.getDoUuTien(), DoUuTien.TRUNG_BINH.getGiaTri())) {
                tv_doUuTien.setTextColor(context.getColor(R.color.amber_600));
            }
            else if (Objects.equals(congViec.getDoUuTien(), DoUuTien.CAO.getGiaTri())) {
                tv_doUuTien.setTextColor(context.getColor(R.color.red_600));
            }
        }

        else if (resource == R.layout.layout_item_cv_danh_sach_cong_viec) {
            TextView tv_lidscv_tenCongViec = view.findViewById(R.id.tv_lidscv_tenCongViec);
            TextView tv_lidscv_thoiHanCongViec = view.findViewById(R.id.tv_lidscv_thoiHanCongViec);
            TextView tv_lidscv_doUuTien = view.findViewById(R.id.tv_lidscv_doUuTien);
            TextView tv_lidscv_trangThai = view.findViewById(R.id.tv_lidscv_trangThai);
            ImageView iv_lidscv_chinhSuaCongViec = view.findViewById(R.id.iv_lidscv_chinhSuaCongViec);
            ImageView iv_lidscv_thongTinCongViec = view.findViewById(R.id.iv_lidscv_thongTinCongViec);
            ImageView iv_lidscv_hoanThanhCongViec = view.findViewById(R.id.iv_lidscv_hoanThanhCongViec);
            ImageView iv_lidscv_xoaCongViec = view.findViewById(R.id.iv_lidscv_xoaCongViec);

            tv_lidscv_tenCongViec.setText(congViec.getTenCongViec());
            tv_lidscv_thoiHanCongViec.setText("Hạn: " + (congViec.getNgayDenHan() == null ? "Không có ngày đến hạn" : congViec.getNgayDenHan()));

            tv_lidscv_doUuTien.setText(congViec.getDoUuTien());
            if (Objects.equals(congViec.getDoUuTien(), DoUuTien.THAP.getGiaTri())) {
                tv_lidscv_doUuTien.setTextColor(context.getColor(R.color.green_600));
                tv_lidscv_doUuTien.setBackground(AppCompatResources.getDrawable(context, R.drawable.card_rectangle_green));
            }
            else if (Objects.equals(congViec.getDoUuTien(), DoUuTien.TRUNG_BINH.getGiaTri())) {
                tv_lidscv_doUuTien.setTextColor(context.getColor(R.color.amber_600));
                tv_lidscv_doUuTien.setBackground(AppCompatResources.getDrawable(context, R.drawable.card_rectangle_amber));
            }
            else if (Objects.equals(congViec.getDoUuTien(), DoUuTien.CAO.getGiaTri())) {
                tv_lidscv_doUuTien.setTextColor(context.getColor(R.color.red_600));
                tv_lidscv_doUuTien.setBackground(AppCompatResources.getDrawable(context, R.drawable.card_rectangle_red));
            }

            tv_lidscv_trangThai.setText(congViec.getTrangThai());
            // Kiểm tra trạng thái công việc và gán các màu tương ứng nếu chưa quá hạn
            if (Objects.equals(congViec.getTrangThai(), TrangThai.CHUA_THUC_HIEN.getGiaTri()) && !congViec.isQuaHan()) {
                tv_lidscv_trangThai.setTextColor(context.getColor(R.color.blue_600));
                tv_lidscv_trangThai.setBackground(AppCompatResources.getDrawable(context, R.drawable.card_rectangle_blue));
            }
            else if (Objects.equals(congViec.getTrangThai(), TrangThai.DANG_THUC_HIEN.getGiaTri()) && !congViec.isQuaHan()) {
                tv_lidscv_trangThai.setTextColor(context.getColor(R.color.amber_600));
                tv_lidscv_trangThai.setBackground(AppCompatResources.getDrawable(context, R.drawable.card_rectangle_amber));
            }
            else if (Objects.equals(congViec.getTrangThai(), TrangThai.DA_HOAN_THANH.getGiaTri()) && !congViec.isQuaHan()) {
                tv_lidscv_trangThai.setTextColor(context.getColor(R.color.green_600));
                tv_lidscv_trangThai.setBackground(AppCompatResources.getDrawable(context, R.drawable.card_rectangle_green));
            }
            else if (congViec.isQuaHan()) {
                tv_lidscv_trangThai.setText(TrangThai.QUA_HAN.getGiaTri());
                tv_lidscv_trangThai.setTextColor(context.getColor(R.color.red_600));
                tv_lidscv_trangThai.setBackground(AppCompatResources.getDrawable(context, R.drawable.card_rectangle_red));
            }

            // Ẩn bớt các nút theo trạng thái
            if (Objects.equals(congViec.getTrangThai(), TrangThai.DA_HOAN_THANH.getGiaTri())) {
                iv_lidscv_chinhSuaCongViec.setVisibility(View.GONE);
                iv_lidscv_hoanThanhCongViec.setVisibility(View.GONE);
            }
            else if (congViec.isQuaHan()) {
                iv_lidscv_chinhSuaCongViec.setVisibility(View.VISIBLE);
                iv_lidscv_hoanThanhCongViec.setVisibility(View.GONE);
            }
            else {
                iv_lidscv_chinhSuaCongViec.setVisibility(View.VISIBLE);
                iv_lidscv_hoanThanhCongViec.setVisibility(View.VISIBLE);
            }


            iv_lidscv_chinhSuaCongViec.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    context.startActivity(
                            new Intent(context, SuaCongViecActivity.class)
                                    .putExtra("MA_CONG_VIEC", congViec.getMaCongViec())
                    );
                }
            });

            iv_lidscv_thongTinCongViec.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    context.startActivity(
                            new Intent(context, ThongTinCongViecActivity.class)
                                    .putExtra("MA_CONG_VIEC", congViec.getMaCongViec())
                    );
                }
            });

            iv_lidscv_hoanThanhCongViec.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Dialog dialog = new Dialog(context);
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
                        tv_dht_trangThai.setTextColor(context.getColor(R.color.blue_600));
                    else if (Objects.equals(congViec.getTrangThai(), TrangThai.DANG_THUC_HIEN.getGiaTri()) && !congViec.isQuaHan())
                        tv_dht_trangThai.setTextColor(context.getColor(R.color.amber_600));
                    else if (congViec.isQuaHan())
                        tv_dht_trangThai.setTextColor(context.getColor(R.color.red_600));

                    b_dht_xacNhan.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            CongViecDAO congViecDAO = new CongViecDAO(context);
                            CongViec cvHoanThanh = congViecDAO.layCongViecTheoMa(congViec.getMaCongViec(), SessionManager.layMaNguoiDung(context));
                            cvHoanThanh.setTrangThai(TrangThai.DA_HOAN_THANH.getGiaTri());
                            congViecDAO.capNhatCongViec(cvHoanThanh);
                            Toast.makeText(context, "Cập nhật trạng thái thành công", Toast.LENGTH_SHORT).show();
                            dialog.cancel();

                            CongViecActivity congViecActivity = (CongViecActivity) getContext();
                            congViecActivity.reloadCongViec();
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

            iv_lidscv_xoaCongViec.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Dialog dialog = new Dialog(context);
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
                        tv_xcv_trangThai.setTextColor(context.getColor(R.color.blue_600));
                    else if (Objects.equals(congViec.getTrangThai(), TrangThai.DANG_THUC_HIEN.getGiaTri()) && !congViec.isQuaHan())
                        tv_xcv_trangThai.setTextColor(context.getColor(R.color.amber_600));
                    else if (Objects.equals(congViec.getTrangThai(), TrangThai.DA_HOAN_THANH.getGiaTri()) && !congViec.isQuaHan())
                        tv_xcv_trangThai.setTextColor(context.getColor(R.color.green_600));
                    else if (congViec.isQuaHan())
                        tv_xcv_trangThai.setTextColor(context.getColor(R.color.red_600));

                    b_xcv_xacNhan.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            CongViecDAO congViecDAO = new CongViecDAO(context);
                            congViecDAO.xoaCongViec(congViec.getMaCongViec(), SessionManager.layMaNguoiDung(context));
                            Toast.makeText(context, "Xóa công việc thành công", Toast.LENGTH_SHORT).show();
                            dialog.cancel();

                            CongViecActivity congViecActivity = (CongViecActivity) getContext();
                            congViecActivity.reloadCongViec();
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

        return view;
    }
}
