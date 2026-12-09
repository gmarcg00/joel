package com.example.menusclase;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MenusActivity extends AppCompatActivity {

    // CONSTANTES PARA ASIGNAR A LOS ITEMS DEL MENÚ
    private static final int MNU_OPC1 = 1;
    private static final int MNU_OPC2 = 2;
    private static final int MNU_OPC3 = 3;
    private static final int SMUOPC31 = 31;
    private static final int SMUOPC32 = 32;

    protected TextView control;
    protected TextView control2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        //ESTO LO GENERA AUTOMÁTICAMENTE ANDROID STUDIO
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menus);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //AQUÍ ASOCIAMOS LOS MENÚS CONTEXTUALES A LOS CONTROLES Y LOS REGISTRAMOS
        control = findViewById(R.id.txtmenu);
        registerForContextMenu(control);

        control2 = findViewById(R.id.txtmenu2);
        registerForContextMenu(control2);
    }

    //ESTE MÉT0DO PERMITE ASIGNAR A CADA CONTROL LOS ELEMENTOS QUE CONTENDRÁ SU MENÚ CONTEXTUAL (INFLARLO).
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        // menu -> Menú sobre el que se inflará
        // v -> Vista sobre la que se invoca (cada textview en este caso)
        // menuInfo -> información del menú contextual

        super.onCreateContextMenu(menu, v, menuInfo);

        MenuInflater inflater = getMenuInflater();

        if(v.getId() == R.id.txtmenu){
            inflater.inflate(R.menu.menucontext, menu);
        }

        if(v.getId() == R.id.txtmenu2){
            inflater.inflate(R.menu.segundocontext, menu);
        }

    }

    //MÉT0DO QUE SE ENCARGA DE GESTIONAR LA ACCIÓN DE CADA ELEMENTO DEL MENÚ CONTEXTUAL
    public boolean onContextItemSelected(MenuItem item) {

        TextView texto = (TextView)findViewById(R.id.txtmenu2);

        if (item.getItemId() == R.id.opcBorrar) {
                texto.setText("Borrar");
        }else if(item.getItemId() ==R.id.opcDibujar) {
            texto.setText("Dibujar");
        }else{
            texto.setText("Otro");
        }
        return true;
    }

    //MÉT0DO QUE SE ENCARGA DE INFLAR EL MENÚ CON LAS OPCIONES RECIBIDAS EN EL XML
    // AÑADIR EN EL MANIFEST LA SIGUIENTE LÍNEA PARA QUE APAREZCA EL MENÚ
    // android:theme="@style/Theme.AppCompat.Dark"
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_prueba, menu);
        return true;
    }



    //ALTERNATIVA MEDIANTE CÓDIGO PARA CREAR MENÚS
    /*
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(Menu.NONE, MNU_OPC1, Menu.NONE, "Opcion1")
                .setIcon(android.R.drawable.ic_menu_preferences);
        menu.add(Menu.NONE, MNU_OPC2, Menu.NONE, "Opcion2")
                .setIcon(android.R.drawable.ic_menu_compass);
        SubMenu smnu =
                menu.addSubMenu(Menu.NONE, MNU_OPC3, Menu.NONE, "Opcion3")
                        .setIcon(android.R.drawable.ic_menu_agenda);
        smnu.add(Menu.NONE, SMUOPC31, Menu.NONE, "Opcion 3.1");

        smnu.add(Menu.NONE, SMUOPC31, Menu.NONE, "Opcion 3.2");
        return true;
    }*/

    //MÉT0DO PARA GESTIONAR LO QUE HACE CADA ELEMENTO DEL MENÚ
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if(item.getItemId() == MNU_OPC1){
            //Hago una cosa...
        }

        // ...

        if(item.getItemId() == SMUOPC31){
            //Hago otra cosa...
        }

        //Muestro un mensaje de la opción elegida.
        Toast tst = Toast.makeText(this, item.getItemId()+" - "+item.getTitle(), Toast.LENGTH_LONG);
        tst.show();

        return true;
    }
}