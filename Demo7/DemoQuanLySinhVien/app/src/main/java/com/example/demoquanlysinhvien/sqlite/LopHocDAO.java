package com.example.demoquanlysinhvien.sqlite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.demoquanlysinhvien.model.LopHoc;

import java.util.ArrayList;
import java.util.List;

public class LopHocDAO {
    private SQLiteDatabase db;

    public LopHocDAO(Context context) {
        Dbhelper dbhelper = new Dbhelper(context);
        this.db = dbhelper.getWritableDatabase();
    }

    public long insert(LopHoc lopHoc) {
        ContentValues values = new ContentValues();
        values.put("tenlop", lopHoc.getTenlophoc());
        return db.insert("lophocs", null, values);
    }

    public List<LopHoc> getAll() {
        String sql = "SELECT * FROM lophocs";
        return get(sql);
    }

    private List<LopHoc> get(String sql, String... selectArgs) {
        List<LopHoc> list = new ArrayList<>();
        Cursor cursor = db.rawQuery(sql, selectArgs);
        while (cursor.moveToNext()) {
            LopHoc lopHoc = new LopHoc();
            lopHoc.setId(cursor.getInt(0));
            lopHoc.setTenlophoc(cursor.getString(1));
            list.add(lopHoc);
        }
        cursor.close();
        return list;
    }

    public long delete(int id) {
        return db.delete("lophocs", "ID=?", new String[]{String.valueOf(id)});
    }
}