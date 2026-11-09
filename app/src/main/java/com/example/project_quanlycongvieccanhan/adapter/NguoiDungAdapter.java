package com.example.project_quanlycongvieccanhan.adapter;

import android.app.Activity;
import android.widget.ArrayAdapter;

import androidx.annotation.NonNull;

import com.example.project_quanlycongvieccanhan.model.NguoiDung;

import java.util.List;

public class NguoiDungAdapter extends ArrayAdapter<NguoiDung> {
    Activity context;
    int resource;
    List<NguoiDung> objects;

    public NguoiDungAdapter(@NonNull Activity context, int resource, @NonNull List<NguoiDung> objects) {
        super(context, resource, objects);
        this.objects = objects;
        this.context = context;
        this.resource = resource;
    }
}
