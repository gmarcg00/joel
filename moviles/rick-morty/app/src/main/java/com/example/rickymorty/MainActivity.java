package com.example.rickymorty;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.jar.JarEntry;

public class MainActivity extends AppCompatActivity {

    private TextView textoNombre, textoContrasena;
    private Button botonSiguiente;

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
    }

    private void recogerElementosVisuales() {
        textoNombre = findViewById(R.id.txNombre);
        textoContrasena = findViewById(R.id.txContraseña);
        botonSiguiente = findViewById(R.id.btnSiguiente);
        botonSiguiente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean resultado = comprobarNombreContrasena();
                if(resultado){
                    cambioActivity();
                }
            }
        });
    }
    private boolean comprobarNombreContrasena() {
        boolean resultado = true;
        if(textoNombre.getText().toString().isEmpty()) {
            Toast.makeText(this,"Requiere un nombre para continuar",Toast.LENGTH_LONG).show();
            resultado = false;
        }
        if(textoContrasena.getText().toString().isEmpty()) {
            Toast.makeText(this,"Requiere una contraseña para continuar",Toast.LENGTH_LONG).show();
            resultado = false;
        }
        return resultado;
    }

    private void cambioActivity() {
        Intent intent = new Intent(MainActivity.this,RickAndMorty.class);
        startActivity(intent);
    }
}