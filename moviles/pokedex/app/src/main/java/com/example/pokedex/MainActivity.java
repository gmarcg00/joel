package com.example.pokedex;

import static android.widget.Toast.LENGTH_LONG;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    Button btnBuscar, btnGuardar, btnLimpiar, btnBorrar;
    EditText editNombre, editNota;
    TextView txTexto;
    Pokemon pokemon;
    RecyclerView ficha;

    private PokemonDB gestorDB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        recogerElementosVisuales();
        asignarEscuchadores();
        levantarBaseDeDatos();
    }

    private void recogerElementosVisuales() {
        btnBuscar = findViewById(R.id.button);
        btnGuardar = findViewById(R.id.button2);
        btnGuardar.setEnabled(false);
        btnLimpiar = findViewById(R.id.button3);
        btnBorrar = findViewById(R.id.button4);
        editNombre = findViewById(R.id.editTextText);
        editNota = findViewById(R.id.editTextText2);
        txTexto = findViewById(R.id.textView);
        ficha  = findViewById(R.id.reciclador);
        ficha.setLayoutManager(new LinearLayoutManager(this));
    }

    private void asignarEscuchadores() {
        btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                searchPokemon();
            }
        });
        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarPokemon();
            }
        });
        btnBorrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });
        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetarCampos();
            }
        });
    }

    private void searchPokemon() {
        String texto = editNombre.getText().toString();

        Retrofit retro = new Retrofit.Builder()
                .baseUrl("https://pokeapi.co/api/v2/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiPoke servicio = retro.create(ApiPoke.class);

        Call<PokemonApi> llamada = servicio.obtenerPokemon(texto);

        llamada.enqueue(new Callback<PokemonApi>() {
            @Override
            public void onResponse(Call<PokemonApi> call, Response<PokemonApi> response) {
                if(response.isSuccessful()) {
                    PokemonApi respuesta = response.body();
                    btnGuardar.setEnabled(true);
                    pokemon = new Pokemon(respuesta.getIdPokemon(),respuesta.getNombrePokemon(),respuesta.getAlturaPokemon(),respuesta.getPesoPokemon());
                    txTexto.setText(pokemon.getInfo());
                } else {
                    Toast.makeText(getApplicationContext(),"Pokemon no encontrado",Toast.LENGTH_LONG).show();
                    editNombre.setText("");
                }
            }
            @Override
            public void onFailure(Call<PokemonApi> call, Throwable t) {
                Toast.makeText(getApplicationContext(),"Error en la conexion",Toast.LENGTH_LONG).show();
            }
        });
    }

    private void levantarBaseDeDatos() {
        gestorDB = new PokemonDB(this);
        obtenerPokemons();
    }

    private void obtenerPokemons() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                gestorDB.openForRead();
                final List<Pokemon> lista = gestorDB.obtenerPokemons();
                gestorDB.close();

                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        actualizarListaEnPantalla(lista);
                    }
                });
            }
        }).start();
    }

    private void actualizarListaEnPantalla(List<Pokemon> lista) {
        PokemonAdapter adaptador = new  PokemonAdapter(lista);
        ficha.setAdapter(adaptador);
    }

    private void guardarPokemon() {
        if(editNombre.getText().toString().isEmpty()) {
            Toast.makeText(MainActivity.this,"Necesitas Buscar un pokemon para guardarlo",LENGTH_LONG).show();
            return;
        }
        pokemon.setNota(editNota.getText().toString());
        guardarPokemon(pokemon);
        resetarCampos();
    }

    private void guardarPokemon(Pokemon pokemon) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                gestorDB.openForWrite();
                gestorDB.insertarPokemon(pokemon);
                gestorDB.close();
                obtenerPokemons();
            }
        }).start();
    }

    private void resetarCampos() {
        editNombre.setText("");
        editNota.setText("");
        txTexto.setText("");
    }

}