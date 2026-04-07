package com.example.demogridviewnangcao;

import android.os.Bundle;
import android.widget.GridView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.demogridviewnangcao.model.HinhAnh;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList arrayHinhAnh;
    HinhAnhAdapter adapter;
    GridView gvHinhAnh;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ArrayList arrayHinhAnh = new ArrayList();
        arrayHinhAnh.add(new HinhAnh(R.drawable.hinh1, "Hinh 1"));
        arrayHinhAnh.add(new HinhAnh(R.drawable.hinh2, "Hinh 2"));
        arrayHinhAnh.add(new HinhAnh(R.drawable.hinh3, "Hinh 3"));
        arrayHinhAnh.add(new HinhAnh(R.drawable.hinh4, "Hinh 4"));
        arrayHinhAnh.add(new HinhAnh(R.drawable.hinh5, "Hinh 5"));
        arrayHinhAnh.add(new HinhAnh(R.drawable.hinh6, "Hinh 6"));
        arrayHinhAnh.add(new HinhAnh(R.drawable.hinh7, "Hinh 7"));
        arrayHinhAnh.add(new HinhAnh(R.drawable.hinh8, "Hinh 8"));
        arrayHinhAnh.add(new HinhAnh(R.drawable.hinh9, "Hinh 9"));

        gvHinhAnh = findViewById(R.id.gvHinhAnh);
        adapter = new HinhAnhAdapter(this, R.layout.cell_gridview, arrayHinhAnh);
        gvHinhAnh.setAdapter(adapter);


    }
}