package com.example.orbitallinkresuelto;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    @GET("lanzamientos.json")
    Call<List<Mision>> getLanzamientos();

}