package com.example.chucknorris_retrofit_sql;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class ChistesHelper extends SQLiteOpenHelper {

    public static final String TABLA_CHISTES = "FRASES_CHUCK";
    public static final String COL_ID = "ID";
    public static final String COL_CHISTE = "CHISTE";
    public static final String COL_ID_CHISTE = "ID_CHISTE";
    public static final String COL_FECHA_CREACION = "FECHA_CREACION";

    private static final String CREATE_BD = "CREATE TABLE " + TABLA_CHISTES +
            " (" + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_CHISTE + " TEXT NOT NULL, " +
            COL_ID_CHISTE + " TEXT NOT NULL, " +
            COL_FECHA_CREACION + " TEXT NOT NULL" +
            ")";

    public ChistesHelper(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }


    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_BD);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_CHISTES);
        onCreate(db);
    }
}
