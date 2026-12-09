package com.example.pokedex;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class PokemonDB {

    private static final int VERSION = 1;
    private static final String BD_NOMBRE = "Pokemon.bd";

    private SQLiteDatabase bd;
    private PokemonHelper helper;

    public PokemonDB(Context context) {
        helper = new PokemonHelper(context, BD_NOMBRE, null, VERSION);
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

    public long insertarPokemon(Pokemon pokemon) {
        ContentValues content = new ContentValues();
        //EL ID ES AUTOINCREMENTAL, NO LO PASAMOS
        content.put(PokemonHelper.COL_ID_POKEMON, pokemon.getId());
        content.put(PokemonHelper.COL_NOMBRE_POKEMON, pokemon.getNombre());
        content.put(PokemonHelper.COL_ALTURA_POKEMON, pokemon.getAltura());
        content.put(PokemonHelper.COL_PESO_POKEMON, pokemon.getPeso());
        content.put(PokemonHelper.COL_NOTA_POKEMON, pokemon.getNota());
        return bd.insert(PokemonHelper.TABLA_POKEMONS, null, content);
    }
    public long borrarPokemons() {
        return bd.delete(PokemonHelper.TABLA_POKEMONS,"",new String[0]);
    }

    public List<Pokemon> obtenerPokemons() {
        List<Pokemon> listaPokemon = new ArrayList<>();
        // Ejecutamos la consulta SELECT
        String sql = " SELECT * FROM " + PokemonHelper.TABLA_POKEMONS;
        Cursor cursor = bd.rawQuery("SELECT * FROM " + PokemonHelper.TABLA_POKEMONS, null);

        if (cursor.getCount() > 0) { // Comprobamos si hay resultados
            while (cursor.moveToNext()) { // Recorremos los registros
                // Extraemos los datos por el índice de columna
                int id = cursor.getInt(0);
                int idPokemon = cursor.getInt(1);
                String nombrePokemon = cursor.getString(2);
                int alturaPokemon = cursor.getInt(3);
                int pesoPokemon = cursor.getInt(4);
                String notaPokemon = cursor.getString(5);

                listaPokemon.add(new Pokemon(idPokemon,nombrePokemon,alturaPokemon,pesoPokemon,notaPokemon));
            }
        }
        cursor.close(); // Siempre cerrar el cursor al terminar
        return listaPokemon;
    }

}
