package com.example.chucknorris_retrofit_sql;

import static android.widget.Toast.LENGTH_LONG;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    private EditText etChiste, etId, etFecha;
    private Button btnGuardar, btnLimpiar, btnPedirChiste;
    private ChistesDB gestorDB;
    private RecyclerView rvChistes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recogerElementosVisuales();
        anadirEscuchadores();
        levantarBaseDatoas();
    }
    private void recogerElementosVisuales() {
        etChiste = findViewById(R.id.pablo_et_titulo);
        etId = findViewById(R.id.pablo_et_cuerpo);
        etFecha = findViewById(R.id.pablo_et_fecha);
        btnGuardar = findViewById(R.id.pablo_btn_guardar);
        btnLimpiar = findViewById(R.id.pablo_btn_limpiar);
        btnPedirChiste = findViewById(R.id.pablo_btn_solicitar);
        rvChistes = findViewById(R.id.pablo_recycler_view);
        rvChistes.setLayoutManager(new LinearLayoutManager(this));
    }
    private void anadirEscuchadores() {
        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarNota();
            }
        });
        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                limpiarNotas();
            }
        });
        btnPedirChiste.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pedirChiste();
            }
        });
    }

    private void levantarBaseDatoas() {
        gestorDB = new ChistesDB(this);
        obtenerChistes();
    }

    private void obtenerChistes() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                gestorDB.openForRead();
                final List<FraseChuck> lista = gestorDB.obtenerFraseSChuck();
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

    private void actualizarListaEnPantalla(List<FraseChuck> lista) {
        ChistesAdapter adaptador = new  ChistesAdapter(lista);
        rvChistes.setAdapter(adaptador);
    }


    private void pedirChiste() {
        Retrofit retro = new Retrofit.Builder()
                .baseUrl("https://api.chucknorris.io/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiChuck servicio = retro.create(ApiChuck.class);

        Call<FraseChuckApi> llamada = servicio.obtenerFrase();

        llamada.enqueue(new Callback<FraseChuckApi>() {
            @Override
            public void onResponse(Call<FraseChuckApi> call, Response<FraseChuckApi> response) {
                if(response.isSuccessful() && response.body() != null) {
                    FraseChuckApi frase = response.body();
                    FraseChuck fraseBD = new FraseChuck(frase.getIdChiste(),frase.getChiste(),frase.getFechaCreacion());
                    guardarChiste(fraseBD);
                } else {
                    Toast.makeText(getApplicationContext(), "No se pudo obtener el chiste", Toast.LENGTH_LONG).show();
                }

            }
            @Override
            public void onFailure(Call<FraseChuckApi> call, Throwable t) {
                Toast.makeText(getApplicationContext(),"Error en la peticion", Toast.LENGTH_LONG).show();
            }
        });
    }

    private void guardarNota() {
        if(etId.getText().toString().isEmpty()) {
            Toast.makeText(MainActivity.this,"Rellene el campo ID",LENGTH_LONG).show();
            return;
        }
        if(etChiste.getText().toString().isEmpty()) {
            Toast.makeText(MainActivity.this,"Rellene el campo TEXTO",LENGTH_LONG).show();
            return;
        }
        if(etFecha.getText().toString().isEmpty()) {
            Toast.makeText(MainActivity.this,"Rellene el campo FECHA",LENGTH_LONG).show();
            return;
        }
        FraseChuck fraseChuck = new FraseChuck(etId.getText().toString(),etChiste.getText().toString(),etFecha.getText().toString());
        guardarChiste(fraseChuck);
        resetearCampos();
    }

    private void resetearCampos() {
        etId.setText("");
        etChiste.setText("");
        etFecha.setText("");
    }

    private void guardarChiste(FraseChuck fraseBD) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                gestorDB.openForWrite();
                gestorDB.insertarChiste(fraseBD);
                gestorDB.close();
                obtenerChistes();
            }
        }).start();
    }

    private void limpiarNotas() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                gestorDB.openForWrite();
                gestorDB.borrarChistes();
                gestorDB.close();
                obtenerChistes();
            }
        }).start();
    }
}
