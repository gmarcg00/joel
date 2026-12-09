package com.example.repaso_navegaciones_viewreciclar;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button boton;
    private EditText textoNombre, textoEdad, textoNumero;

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
        boton = findViewById(R.id.btnConfirmar);
        boton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pasarObjeto();
            }
        });
        textoNombre = findViewById(R.id.textoNombre);
        textoEdad = findViewById(R.id.textoEdad);
        textoNumero = findViewById(R.id.textoNumero);
    }

    private void pasarObjeto() {
        String nombre = textoNombre.getText().toString();
        int edad = Integer.parseInt(textoEdad.getText().toString());
        String numero = textoNumero.getText().toString();

        Persona persona = new Persona(nombre,edad,numero);
        Intent intent = new Intent(this, MainActivity2.class);
        intent.putExtra("persona",persona);
        startActivity(intent);
    }
}