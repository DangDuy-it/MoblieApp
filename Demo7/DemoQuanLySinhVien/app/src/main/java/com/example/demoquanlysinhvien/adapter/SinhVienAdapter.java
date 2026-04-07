package com.example.demoquanlysinhvien.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.demoquanlysinhvien.R;
import com.example.demoquanlysinhvien.helper.DateTimeHelper;
import com.example.demoquanlysinhvien.model.SinhVien;

import java.util.List;

public class SinhVienAdapter extends BaseAdapter {
    private Context context;
    private List<SinhVien> sinhVienList;

    public SinhVienAdapter(Context context, List<SinhVien> sinhVienList) {
        this.context = context;
        this.sinhVienList = sinhVienList;
    }

    @Override public int getCount() { return sinhVienList.size(); }
    @Override public Object getItem(int i) { return sinhVienList.get(i); }
    @Override public long getItemId(int i) { return i; }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.layout_sinhvien_items, null);
        }

        TextView tvID = view.findViewById(R.id.tvID);
        TextView tvHoten = view.findViewById(R.id.tvHoten);
        TextView tvNgaysinh = view.findViewById(R.id.tvNgaysinh);

        SinhVien sv = sinhVienList.get(i);
        tvID.setText(sv.getId());
        tvHoten.setText(sv.getHoten());
        tvNgaysinh.setText(DateTimeHelper.toString(sv.getNgaysinh()));

        return view;
    }
}