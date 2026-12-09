package com.example.chucknorris_retrofit_sql;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class ChistesDB {
    private static final int VERSION = 1;
    private static final String BD_NOMBRE = "Chuck_Norris.bd";

    private SQLiteDatabase bd;
    private ChistesHelper helper;

    public ChistesDB(Context context) {
        helper = new ChistesHelper(context, BD_NOMBRE, null, VERSION);
    }

    public void openForWrite() {
        bd = helper.getWritableDatabase();
    }

    public void openForRead() {
        bd = helper.getReadableDatabase();
    }

    public void close() {
        if (bd != null) bd.close();
    }

    public long insertarChiste(FraseChuck chuck) {
        ContentValues content = new ContentValues();
        //EL ID ES AUTOINCREMENTAL, NO LO PASAMOS
        content.put(ChistesHelper.COL_CHISTE, chuck.getChiste());
        content.put(ChistesHelper.COL_ID_CHISTE, chuck.getIdChiste());
        content.put(ChistesHelper.COL_FECHA_CREACION, chuck.getFechaCreacion());
        return bd.insert(ChistesHelper.TABLA_CHISTES, null, content);
    }

    public long borrarChistes() {
        return bd.delete(ChistesHelper.TABLA_CHISTES,"",new String[0]);
    }

    public List<FraseChuck> obtenerFraseSChuck() {
        List<FraseChuck> listaChistes = new ArrayList<>();
        // Ejecutamos la consulta SELECT
        String sql = " SELECT * FROM " + ChistesHelper.TABLA_CHISTES;
        Cursor cursor = bd.rawQuery("SELECT * FROM " + ChistesHelper.TABLA_CHISTES, null);

        if (cursor.getCount() > 0) { // Comprobamos si hay resultados
            while (cursor.moveToNext()) { // Recorremos los registros
                // Extraemos los datos por el índice de columna
                int id = cursor.getInt(0);
                String chiste = cursor.getString(1);
                String idChiste = cursor.getString(2);
                String fechaCreacion = cursor.getString(3);

                listaChistes.add(new FraseChuck(idChiste, chiste, fechaCreacion));
            }
        }
        cursor.close(); // Siempre cerrar el cursor al terminar
        return listaChistes;
    }
}
