package com.example.demoquanlysinhvien.sqlite;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;


import com.example.demoquanlysinhvien.helper.DateTimeHelper;
import com.example.demoquanlysinhvien.model.SinhVien;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

public class SinhVienDAO {
    private SQLiteDatabase db;

    public SinhVienDAO(Context context) {
        Dbhelper dbhelper = new Dbhelper(context);
        this.db = dbhelper.getWritableDatabase();
    }

    public long insert(SinhVien sv) {
        ContentValues values = new ContentValues();
        values.put("id", sv.getId());
        values.put("hoten", sv.getHoten());
        values.put("ngaysinh", DateTimeHelper.toString(sv.getNgaysinh()));
        values.put("lophocid", sv.getLophocid());
        return db.insert("sinhviens", null, values);
    }

    public List<SinhVien> getAllByLophoc(int lophocid) throws ParseException {
        String sql = "SELECT * FROM sinhviens WHERE lophocid = ?";
        return get(sql, String.valueOf(lophocid));
    }

    private List<SinhVien> get(String sql, String... selectArgs) throws ParseException {
        List<SinhVien> list = new ArrayList<>();
        Cursor cursor = db.rawQuery(sql, selectArgs);
        while (cursor.moveToNext()) {
            SinhVien sv = new SinhVien();
            sv.setId(cursor.getString(0));
            sv.setHoten(cursor.getString(1));
            sv.setNgaysinh(DateTimeHelper.toDate(cursor.getString(2)));
            sv.setLophocid(cursor.getInt(3));
            list.add(sv);
        }
        cursor.close();
        return list;
    }

    public long delete(String id) {
        return db.delete("sinhviens", "id=?", new String[]{id});
    }
}