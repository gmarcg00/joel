package com.example.cochehomer;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private List<Vehiculo> listaVehiculos;
    private EditText textoNombre, textoMatricula;
    private Button btnMatricula;
    private ToggleButton tgBurbuja, tgBocina, tgPortaVasos;
    private RadioGroup grupoRuedas, grupoColor, grupoComplemento;
    private TextView complementos, burbuja, portaVasos;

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
        listaVehiculos = new ArrayList<>();
    }

    private void recogerElementosVisuales() {
        textoNombre = findViewById(R.id.editTextText);
        textoMatricula = findViewById(R.id.matricula);
        btnMatricula = findViewById(R.id.btnMatricula);
        tgBurbuja = findViewById(R.id.toggleButtonBurbuja);
        tgBocina = findViewById(R.id.toggleButtonBocina);
        tgPortaVasos = findViewById(R.id.toggleButtonPortavasos);
        grupoColor = findViewById(R.id.radioGroupColores);
        grupoRuedas = findViewById(R.id.radioGroupRuedas);
        grupoComplemento = findViewById(R.id.radioGroupComplementos);
        //Labels
        complementos = findViewById(R.id.txComplementos);
        burbuja = findViewById(R.id.txBurbuja);
        portaVasos = findViewById(R.id.txPortavasos);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.subMenu3Op1) {
            // Acción al pulsar "Nuevo Vehiculo"
            limpiarFormulario();
            return true;
        } else if (id == R.id.subMenu3Op2) {
            // Acción al pulsar "Guardar Vehiculo"
            guardarVehiculo();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void guardarVehiculo() {
        Boolean comprobarResultado = comprobar();
        if(!comprobarResultado){
            Toast.makeText(getApplicationContext(), "Faltan campos por rellenar", Toast.LENGTH_LONG).show();
        } else {
            String nombre = textoNombre.getText().toString();
            String matricula = textoMatricula.getText().toString();
            Boolean tieneBocinas = tgBocina.isActivated();

            int colores = grupoColor.getCheckedRadioButtonId();
            ColorVehiculo color;
            if(colores == R.id.radRojo) {
                color = ColorVehiculo.ROJO;
            } else if(colores == R.id.radAmarillo) {
                color = ColorVehiculo.AMARILLO;
            } else if(colores == R.id.radAzul) {
                color = ColorVehiculo.AZUL;
            } else {
                color = ColorVehiculo.VERDE;
            }

            int ruedas = grupoRuedas.getCheckedRadioButtonId();
            if(ruedas == R.id.radDos) {
                Vehiculo2Ruedas vehiculoDos = new Vehiculo2Ruedas(nombre,2,color,tieneBocinas,matricula,"");
                listaVehiculos.add(vehiculoDos);
            } else if (ruedas == R.id.radTres) {
                int complementos = grupoComplemento.getCheckedRadioButtonId();
                Boolean tieneRueda = false;
                Boolean tieneKit = false;
                if(complementos == R.id.radKit) {
                    tieneKit = true;
                } else {
                    tieneRueda = true;
                }
                Vehiculo3Ruedas vehiculoTres = new Vehiculo3Ruedas(nombre,3,color,tieneBocinas,matricula,"",tieneRueda,tieneKit);
                listaVehiculos.add(vehiculoTres);
            } else {
                Boolean tieneBurbuja = tgBurbuja.isActivated();
                Boolean tienePortavasos = tgPortaVasos.isActivated();

                int complementos = grupoComplemento.getCheckedRadioButtonId();
                Boolean tieneRueda = false;
                Boolean tieneKit = false;
                if(complementos == R.id.radKit) {
                    tieneKit = true;
                } else {
                    tieneRueda = true;
                }
                Vehiculo4Ruedas vehiculoCuatro = new Vehiculo4Ruedas(nombre,4,color,tieneBocinas,matricula,"",tieneRueda,tieneKit,tieneBurbuja,tienePortavasos);
                listaVehiculos.add(vehiculoCuatro);
            }
            Toast.makeText(getApplicationContext(), "Vehiculo Guardado", Toast.LENGTH_LONG).show();
            limpiarFormulario();
        }
    }

    private boolean comprobar() {
        if(textoNombre.getText().toString().equals("")) {
            return false;
        } else if (grupoRuedas.getCheckedRadioButtonId() == -1) {
            return false;
        } else if(grupoComplemento.getCheckedRadioButtonId() == -1 && grupoComplemento.getVisibility() == VISIBLE) {
            return false;
        } else if(grupoColor.getCheckedRadioButtonId() == -1) {
            return false;
        } else if(textoMatricula.getText().toString().equals("")) {
            return false;
        } else {
            return true;
        }
    }

    public void limpiarFormulario(){
        textoNombre.setText("");
        textoMatricula.setText("");
        tgBocina.setChecked(false);
        tgBurbuja.setChecked(false);
        tgPortaVasos.setChecked(false);
        grupoColor.clearCheck();
        grupoRuedas.clearCheck();
        grupoComplemento.clearCheck();
    }

    public void onClick(View v) {
        String consonantes = "bcdfghjklmnñpqrstvwxyz";
        StringBuilder constructor = new StringBuilder();
        Random aleatorio = new Random();
        for(int i = 0; i < 4; i++) {
            constructor.append(aleatorio.nextInt(10));
        }
        for(int i = 0; i < 3; i++) {
            constructor.append(consonantes.charAt(aleatorio.nextInt(20)));
        }
        textoMatricula.setText(constructor.toString().toUpperCase());
    }

    public void showAndHide(View v) {
        int ruedas = grupoRuedas.getCheckedRadioButtonId();

        if(ruedas == R.id.radDos) {
            complementos.setVisibility(INVISIBLE);
            grupoComplemento.setVisibility(INVISIBLE);
            portaVasos.setVisibility(INVISIBLE);
            burbuja.setVisibility(INVISIBLE);
            tgPortaVasos.setVisibility(INVISIBLE);
            tgBurbuja.setVisibility(INVISIBLE);
        } else if (ruedas == R.id.radTres) {
            portaVasos.setVisibility(INVISIBLE);
            burbuja.setVisibility(INVISIBLE);
            tgPortaVasos.setVisibility(INVISIBLE);
            tgBurbuja.setVisibility(INVISIBLE);
            complementos.setVisibility(VISIBLE);
            grupoComplemento.setVisibility(VISIBLE);
        } else {
            complementos.setVisibility(VISIBLE);
            grupoComplemento.setVisibility(VISIBLE);
            portaVasos.setVisibility(VISIBLE);
            burbuja.setVisibility(VISIBLE);
            tgPortaVasos.setVisibility(VISIBLE);
            tgBurbuja.setVisibility(VISIBLE);
        }
    }
}