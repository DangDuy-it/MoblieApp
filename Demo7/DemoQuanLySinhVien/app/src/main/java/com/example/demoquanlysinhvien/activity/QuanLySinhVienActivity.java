package com.example.demoquanlysinhvien.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


import com.example.demoquanlysinhvien.R;
import com.example.demoquanlysinhvien.adapter.SinhVienAdapter;
import com.example.demoquanlysinhvien.helper.DateTimeHelper;
import com.example.demoquanlysinhvien.model.LopHoc;
import com.example.demoquanlysinhvien.model.SinhVien;
import com.example.demoquanlysinhvien.sqlite.LopHocDAO;
import com.example.demoquanlysinhvien.sqlite.SinhVienDAO;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

public class QuanLySinhVienActivity extends AppCompatActivity implements View.OnClickListener {

    private Spinner spLopHoc;
    private EditText edtMaSV, edtHotenSV, edtNgaySinhSV;
    private Button btnLuuSinhVien, btnThoatSinhVien;
    private ListView lvDanhsachSinhvien;

    private List<LopHoc> lopHocList;
    private List<SinhVien> sinhVienList;
    private SinhVienAdapter sinhVienAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quan_ly_sinhvien);

        spLopHoc = findViewById(R.id.spLopHoc);
        edtMaSV = findViewById(R.id.edtMaSV);
        edtHotenSV = findViewById(R.id.edtHotenSV);
        edtNgaySinhSV = findViewById(R.id.edtNgaySinhSV);
        btnLuuSinhVien = findViewById(R.id.btnLuuSinhVien);
        btnThoatSinhVien = findViewById(R.id.btnThoatSinhVien);
        lvDanhsachSinhvien = findViewById(R.id.lvDanhsachSinhvien);

        btnLuuSinhVien.setOnClickListener(this);
        btnThoatSinhVien.setOnClickListener(this);

        loadLopHocToSpinner();

        spLopHoc.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                loadSinhVienList();
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        loadSinhVienList();

        // Long click xóa sinh viên
        lvDanhsachSinhvien.setOnItemLongClickListener((parent, view, position, id) -> {
            SinhVien sv = sinhVienList.get(position);
            new SinhVienDAO(this).delete(sv.getId());
            loadSinhVienList();
            Toast.makeText(this, "Đã xóa " + sv.getId(), Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    private void loadLopHocToSpinner() {
        LopHocDAO dao = new LopHocDAO(this);
        lopHocList = dao.getAll();
        ArrayAdapter<LopHoc> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, lopHocList);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spLopHoc.setAdapter(adapter);
    }

    private void loadSinhVienList() {
        if (lopHocList == null || lopHocList.isEmpty()) return;
        int pos = spLopHoc.getSelectedItemPosition();
        LopHoc lop = lopHocList.get(pos);

        try {
            SinhVienDAO dao = new SinhVienDAO(this);
            sinhVienList = dao.getAllByLophoc(lop.getId());
            sinhVienAdapter = new SinhVienAdapter(this, sinhVienList);
            lvDanhsachSinhvien.setAdapter(sinhVienAdapter);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnLuuSinhVien) {
            String maSV = edtMaSV.getText().toString().trim();
            String hoTen = edtHotenSV.getText().toString().trim();
            String ngaySinhStr = edtNgaySinhSV.getText().toString().trim();

            if (maSV.isEmpty() || hoTen.isEmpty() || ngaySinhStr.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ!", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                Date ngaySinh = DateTimeHelper.toDate(ngaySinhStr);
                LopHoc lopSelected = (LopHoc) spLopHoc.getSelectedItem();

                SinhVien sv = new SinhVien(maSV, hoTen, ngaySinh, lopSelected.getId());

                long result = new SinhVienDAO(this).insert(sv);
                if (result > 0) {
                    Toast.makeText(this, "Lưu thành công!", Toast.LENGTH_SHORT).show();
                    edtMaSV.setText("");
                    edtHotenSV.setText("");
                    edtNgaySinhSV.setText("");
                    loadSinhVienList();
                } else {
                    Toast.makeText(this, "Mã SV đã tồn tại!", Toast.LENGTH_SHORT).show();
                }
            } catch (ParseException e) {
                Toast.makeText(this, "Ngày sinh sai định dạng (dd/MM/yyyy)!", Toast.LENGTH_SHORT).show();
            }
        } else if (v.getId() == R.id.btnThoatSinhVien) {
            finish();
        }
    }
}