package com.example.chucknorris_retrofit_sql;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiChuck {

    @GET("jokes/random")
    Call<FraseChuckApi> obtenerFrase();
}
