package com.example.demoquanlysinhvien.sqlite;


import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class Dbhelper extends SQLiteOpenHelper {
    private static final String DB_Name = "QLSinhvien";
    private static final int DB_Version = 1;

    public Dbhelper(@Nullable Context context) {
        super(context, DB_Name, null, DB_Version);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String lophocSQL = "CREATE TABLE lophocs (ID INTEGER PRIMARY KEY AUTOINCREMENT, tenlop TEXT NOT NULL)";
        String sinhvienSQL = "CREATE TABLE sinhviens (id TEXT PRIMARY KEY, hoten TEXT NOT NULL, " +
                "ngaysinh TEXT, lophocid INTEGER, FOREIGN KEY(lophocid) REFERENCES lophocs(ID))";

        sqLiteDatabase.execSQL(lophocSQL);
        sqLiteDatabase.execSQL(sinhvienSQL);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS sinhviens");
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS lophocs");
        onCreate(sqLiteDatabase);
    }
}