package com.example.demoquanlysinhvien.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.demoquanlysinhvien.R;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnDanhMucLopHoc).setOnClickListener(this);
        findViewById(R.id.btnQuanLySinhVien).setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        Intent intent;
        if (view.getId() == R.id.btnDanhMucLopHoc) {
            intent = new Intent(MainActivity.this, DanhMucLopHocActivity.class);
            startActivity(intent);
        } else if (view.getId() == R.id.btnQuanLySinhVien) {
            intent = new Intent(MainActivity.this, QuanLySinhVienActivity.class);
            startActivity(intent);
        }
    }
}