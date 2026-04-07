package com.example.demoquanlysinhvien.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.demoquanlysinhvien.R;
import com.example.demoquanlysinhvien.adapter.LopHocAdapter;
import com.example.demoquanlysinhvien.model.LopHoc;
import com.example.demoquanlysinhvien.sqlite.LopHocDAO;

import java.util.List;

public class DanhMucLopHocActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText edtTenLopHoc;
    private ListView lvDanhSachLopHoc;
    private List<LopHoc> lopHocList;
    private LopHocAdapter lopHocAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_danh_muc_lop_hoc);

        edtTenLopHoc = findViewById(R.id.edtTenLopHoc);
        lvDanhSachLopHoc = findViewById(R.id.lvdanhsachlophoc);

        findViewById(R.id.btnLuuLopHoc).setOnClickListener(this);
        findViewById(R.id.btnThoatLopHoc).setOnClickListener(this);

        fillLopHocListView();
    }

    private void fillLopHocListView() {
        LopHocDAO dao = new LopHocDAO(this);
        lopHocList = dao.getAll();
        lopHocAdapter = new LopHocAdapter(this, lopHocList);
        lvDanhSachLopHoc.setAdapter(lopHocAdapter);

        // Long click để xóa lớp học
        lvDanhSachLopHoc.setOnItemLongClickListener((adapterView, view, i, l) -> {
            LopHoc lopHoc = lopHocList.get(i);
            new LopHocDAO(this).delete(lopHoc.getId());
            fillLopHocListView();
            Toast.makeText(this, "Đã xóa lớp học", Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.btnLuuLopHoc) {
            String tenLop = edtTenLopHoc.getText().toString().trim();
            if (tenLop.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập tên lớp!", Toast.LENGTH_SHORT).show();
                return;
            }

            LopHoc lopHoc = new LopHoc();
            lopHoc.setTenlophoc(tenLop);

            new LopHocDAO(this).insert(lopHoc);
            fillLopHocListView();
            edtTenLopHoc.setText("");
            Toast.makeText(this, "Đã lưu lớp học", Toast.LENGTH_SHORT).show();
        } else if (view.getId() == R.id.btnThoatLopHoc) {
            finish();
        }
    }
}