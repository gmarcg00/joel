package com.example.pokedex;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface ApiPoke {

    @GET("pokemon/{nombre}")
    Call<PokemonApi> obtenerPokemon(@Path("nombre") String nombre);
}
