package com.example.demogridviewnangcao;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.demogridviewnangcao.model.HinhAnh;

import java.util.List;

public class HinhAnhAdapter extends BaseAdapter {
    private Context context;
    private int layout;
    private List<HinhAnh> hinhAnhList;
    public HinhAnhAdapter(Context context, int layout, List<HinhAnh> hinhAnhList) {
        this.context = context;
        this.layout = layout;
        this.hinhAnhList = hinhAnhList;
    }
    @Override
    public int getCount() {
        return hinhAnhList.size();
    }
    @Override
    public Object getItem(int position) {
        return null;
    }
    @Override
    public long getItemId(int position) {
        return 0;
    }
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        convertView =inflater.inflate(layout,null);

        ImageView imageView = convertView.findViewById(R.id.imgHinhAnh);
        TextView textView = convertView.findViewById(R.id.name);

        HinhAnh hinhAnh= hinhAnhList.get(position);
        imageView.setImageResource(hinhAnh.getHinh());
        textView.setText(hinhAnh.getTen());
        return convertView;
    }
}
