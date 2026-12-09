package com.example.rickymorty;

import android.os.Build;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ClienteApi {

    private static Retrofit retrofit = null;

    private static String url = "https://rickandmortyapi.com/api/";

    public static ApiRickMorty getPersonajePeticion() {
        if(retrofit == null){
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
                retrofit = new Retrofit.Builder()
                        .baseUrl(url)
                        .addConverterFactory(GsonConverterFactory.create())
                        .build();
            }
        }
        return retrofit.create(ApiRickMorty.class);
    }


}
