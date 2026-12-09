package com.example.views_botons;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Practica6 extends AppCompatActivity {

    private View cuadrado;
    private Button visibilidad, mover, rotar, escalar, opacidad, reset;
    private float  coordenadaX, coordenadaY;
    private boolean posicionOriginal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_practica6);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        recogerElementosVisuales();
        posicionOriginal = false;
    }

    private void recogerElementosVisuales() {
        cuadrado = findViewById(R.id.cuadro);
        visibilidad = findViewById(R.id.btnVisibilidad);
        mover = findViewById(R.id.btnMover);
        rotar = findViewById(R.id.btnRotar);
        escalar = findViewById(R.id.btnEscalar);
        opacidad = findViewById(R.id.btnEscalar);
        reset = findViewById(R.id.btnReset);
    }


    // Método para ocultar/mostrar
    public void showAndHide(View v) {
        // TODO: completar usando getVisibility() y setVisibility()
        if(cuadrado.getVisibility() == View.INVISIBLE) {
            cuadrado.setVisibility(View.VISIBLE);
        } else {
            cuadrado.setVisibility(View.INVISIBLE);
        }
    }

    // Método para mover
    public void move(View v) {
        // TODO: completar usando setX() y setY()
        if(!posicionOriginal) {
            coordenadaX = cuadrado.getX();
            coordenadaY = cuadrado.getY();
            posicionOriginal = true;
        }
        cuadrado.setX(cuadrado.getX() + 50);
        cuadrado.setY(cuadrado.getY() - 50);
    }

    // Método para rotar
    public void rotate(View v) {
        // TODO: completar usando setRotation()
        float incrementar = cuadrado.getRotation() + 45;
        cuadrado.setRotation(incrementar);
    }

    // Método para escalar
    public void scale(View v) {
        // TODO: completar usando setScaleX() y setScaleY()
        float sizeX = cuadrado.getScaleX() * 2;
        float sizeY = cuadrado.getScaleY() * 2;
        cuadrado.setScaleX(sizeX);
        cuadrado.setScaleY(sizeY);
    }

    // Método para cambiar opacidad
    public void changeOpacity(View v) {
        // TODO: completar usando setAlpha()
        double opacidad = cuadrado.getAlpha() * 0.1;
        cuadrado.setAlpha((float) opacidad);
    }

    // Método para resetear todas las propiedades
    public void resetAll(View v) {
        // TODO: completar para restaurar visibilidad, posición, rotación, escala y opacidad
        cuadrado.setVisibility(View.VISIBLE);
        cuadrado.setRotation(0);
        cuadrado.setScaleX(1);
        cuadrado.setScaleY(1);
        cuadrado.setAlpha(1);
        cuadrado.setX(coordenadaX);
        cuadrado.setY(coordenadaY);

    }

}