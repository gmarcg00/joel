package com.example.rickymorty;


import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface ApiRickMorty {

    @GET("character/{id}")
    Call<Personaje> getPersonaje(@Path("id") int id);

}
