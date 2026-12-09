package com.example.pokedex;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class PokemonHelper extends SQLiteOpenHelper {

    public static final String TABLA_POKEMONS = "POKEMONS";
    public static final String COL_ID = "ID";
    public static final String COL_ID_POKEMON = "ID_POKEMON";
    public static final String COL_NOMBRE_POKEMON = "NOMBRE";
    public static final String COL_ALTURA_POKEMON = "ALTURA";
    public static final String COL_PESO_POKEMON = "PESO";
    public static final String COL_NOTA_POKEMON = "NOTA";

    private static final String CREATE_BD = "CREATE TABLE " + TABLA_POKEMONS +
            " (" + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_ID_POKEMON + " TEXT NOT NULL, " +
            COL_NOMBRE_POKEMON + " TEXT NOT NULL, " +
            COL_ALTURA_POKEMON + " TEXT NOT NULL, " +
            COL_PESO_POKEMON + " TEXT NOT NULL, " +
            COL_NOTA_POKEMON + " TEXT NOT NULL" +
            ")";

    public PokemonHelper(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_BD);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_POKEMONS);
        onCreate(db);
    }
}
