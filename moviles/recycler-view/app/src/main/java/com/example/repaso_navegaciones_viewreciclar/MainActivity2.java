package com.example.repaso_navegaciones_viewreciclar;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    private TextView textoNombre, textoEdad, textoNumero;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        
        recogerElementosVisuales();
        recogerIntent();
    }

    private void recogerElementosVisuales() {
        textoNombre = findViewById(R.id.textoNombre);
        textoEdad = findViewById(R.id.textoEdad);
        textoNumero = findViewById(R.id.textoNumero);
    }

    private void recogerIntent() {
        Intent intent = getIntent();
        Persona persona = intent.getParcelableExtra("persona");
        textoNombre.setText(persona.getNombre());
        textoEdad.setText(persona.getEdad());
        textoNumero.setText(persona.getNumero());
    }
}