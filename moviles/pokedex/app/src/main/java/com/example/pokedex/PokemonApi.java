package com.example.pokedex;

import com.google.gson.annotations.SerializedName;

public class PokemonApi {

    @SerializedName("id")
    private int idPokemon;
    @SerializedName("name")
    private String nombrePokemon;
    @SerializedName("height")
    private int alturaPokemon;
    @SerializedName("weight")
    private int pesoPokemon;

    public PokemonApi(int idPokemon, String nombrePokemon, int alturaPokemon, int pesoPokemon) {
        this.idPokemon = idPokemon;
        this.nombrePokemon = nombrePokemon;
        this.alturaPokemon = alturaPokemon;
        this.pesoPokemon = pesoPokemon;
    }

    public int getIdPokemon() {
        return idPokemon;
    }

    public void setIdPokemon(int idPokemon) {
        this.idPokemon = idPokemon;
    }

    public String getNombrePokemon() {
        return nombrePokemon;
    }

    public void setNombrePokemon(String nombrePokemon) {
        this.nombrePokemon = nombrePokemon;
    }

    public int getAlturaPokemon() {
        return alturaPokemon;
    }

    public void setAlturaPokemon(int alturaPokemon) {
        this.alturaPokemon = alturaPokemon;
    }

    public int getPesoPokemon() {
        return pesoPokemon;
    }

    public void setPesoPokemon(int pesoPokemon) {
        this.pesoPokemon = pesoPokemon;
    }
}
