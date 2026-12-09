package com.example.orbitallinkresuelto;

import static android.widget.Toast.LENGTH_SHORT;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MisionAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        //Cargar lista por primera vez
        cargarDatos();

        //Asignar la acción del botón de recargar
        ImageButton imgbt = findViewById(R.id.btnReload);
        imgbt.setOnClickListener(v->{
            Toast.makeText(this, "Recargando...", LENGTH_SHORT).show();
            cargarDatos();
        });



    }

    private void cargarDatos() {
        RetrofitClient.getInstance().getLanzamientos().enqueue(new Callback<List<Mision>>() {
            @Override
            public void onResponse(Call<List<Mision>> call, Response<List<Mision>> response) {
                if (response.isSuccessful() && response.body() != null) {

                    List<Mision> lista = response.body();
                    adapter = new MisionAdapter(lista, new MisionAdapter.OnItemClickListener() {
                        @Override
                        public void onItemClick(Mision mision) {
                            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                            intent.putExtra("EXTRA_MISION", mision);
                            startActivity(intent);
                        }
                    });

                    recyclerView.setAdapter(adapter);

                }
            }

            @Override
            public void onFailure(Call<List<Mision>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error de red", LENGTH_SHORT).show();
            }
        });
    }
}