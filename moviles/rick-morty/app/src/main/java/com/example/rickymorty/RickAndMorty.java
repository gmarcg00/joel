package com.example.rickymorty;

import static android.widget.Toast.LENGTH_LONG;
import static android.widget.Toast.makeText;

import android.app.DownloadManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

import java.util.Random;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RickAndMorty extends AppCompatActivity {

    private TextView nombrePersonaje;
    private Button botonSiguiente, botonDescargar;
    private ImageView imagen;
    private Personaje personaje;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rick_and_morty);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        recogerElementosVisuales();
        llamadaApi();
    }

    private void recogerElementosVisuales() {
        botonDescargar = findViewById(R.id.btnGuardar);
        botonDescargar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                descargarImagen();
            }
        });
        botonSiguiente = findViewById(R.id.btnSiguiente);
        botonSiguiente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                llamadaApi();
            }
        });
        imagen = findViewById(R.id.imgPersonaje);
        nombrePersonaje = findViewById(R.id.txNombre);
    }

    private void descargarImagen() {
        DownloadManager manager = (DownloadManager) getSystemService(Context.DOWNLOAD_SERVICE);

        String nombreArchivo = "personaje_" + System.currentTimeMillis() + ".jpg";
        DownloadManager.Request peticion = new DownloadManager.Request(Uri.parse(personaje.getImage()));

        peticion.setTitle("Descargando Imagen");
        peticion.setDescription("Espere a que se complete la descarga");
        peticion.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);

        peticion.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS,nombreArchivo);
        long descargaId = manager.enqueue(peticion);


        Toast.makeText(this,"Descarga añadida a la cola",Toast.LENGTH_LONG).show();
    }


    private void llamadaApi() {
        int numero = generarNumero();
        ClienteApi
                .getPersonajePeticion()
                .getPersonaje(numero)
                .enqueue(new Callback<Personaje>() {
                    @Override
                    public void onResponse(Call<Personaje> call, Response<Personaje> response) {
                        if(response.isSuccessful() && response.body() != null) {
                            personaje = response.body();
                            nombrePersonaje.setText(personaje.getName());
                            Glide.with(RickAndMorty.this)
                                    .load(personaje.getImage())
                                    .circleCrop()
                                    .placeholder(android.R.drawable.ic_menu_gallery)
                                    .error(android.R.drawable.ic_dialog_alert)
                                    .into(imagen);
                        }
                    }

                    @Override
                    public void onFailure(Call<Personaje> call, Throwable t) {
                        Toast.makeText(RickAndMorty.this,"Error de conexion",LENGTH_LONG).show();
                    }
                });
    }

    public int generarNumero(){
        Random aleatorio = new Random();
        int numero = 0;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) {
            numero = aleatorio.nextInt(1,826);
        }
        return numero;
    }
}