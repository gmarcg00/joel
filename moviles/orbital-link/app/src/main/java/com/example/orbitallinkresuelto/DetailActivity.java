package com.example.orbitallinkresuelto;

import android.Manifest;
import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import org.json.JSONException;
import org.json.JSONObject;

public class DetailActivity extends AppCompatActivity {

    private Mision mision;
    private TextView tvNombre, tvDescripcion;
    private ImageView ivPatch;
    private Button btnWeb, btnShare, btnSubscribe, btnDownload;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Recuperar Parcelable
        if (getIntent().hasExtra("EXTRA_MISION")) {
            mision = getIntent().getParcelableExtra("EXTRA_MISION");
        }

        initViews();
        setupData();
        setupListeners();

        checkNotificationPermission();
    }

    private void checkNotificationPermission() {
        // Necesario en Android 13 (Tiramisu) o superior
        // Si no tenemos permiso, lo pedimos
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, 101);
            }
        }
    }

    private void initViews() {
        tvNombre = findViewById(R.id.tvNombreMision);
        tvDescripcion = findViewById(R.id.tvDescripcion);
        ivPatch = findViewById(R.id.ivPatch);
        btnWeb = findViewById(R.id.btnWeb);
        btnShare = findViewById(R.id.btnShare);
        btnSubscribe = findViewById(R.id.btnSubscribe);
        btnDownload = findViewById(R.id.btnDownload);
    }

    private void setupData() {
        if (mision != null) {
            tvNombre.setText(mision.getMision());
            tvDescripcion.setText(mision.getDescripcion());
            Glide.with(this).load(mision.getPatch_img()).into(ivPatch);
        }
    }

    private void setupListeners() {
        //Intent Implícito: Web
        btnWeb.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(mision.getWiki_url()));
            startActivity(intent);
        });

        //Intent Implícito: Compartir, pero especificando que de la opción de elegir aplicación
        btnShare.setOnClickListener(v -> {
            Intent sendIntent = new Intent();
            sendIntent.setAction(Intent.ACTION_SEND);
            sendIntent.putExtra(Intent.EXTRA_TEXT, "¡Mira la misión " + mision.getMision() + "!");
            sendIntent.setType("text/plain");
            startActivity(Intent.createChooser(sendIntent, "Compartir"));
        });

        btnSubscribe.setOnClickListener(v -> suscribirseConVolley());

        btnDownload.setOnClickListener(v -> descargarParche());
    }

    private void suscribirseConVolley() {
        String url = "http://pabloglezs.es/subscribe.php";
        RequestQueue queue = Volley.newRequestQueue(this);

        JSONObject jsonBody = new JSONObject();
        try {
            jsonBody.put("id_mision", mision.getId());
            jsonBody.put("token_usuario", "user_java_123");
        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, url, jsonBody,
                response -> Toast.makeText(DetailActivity.this, "Suscrito: " + response.optString("message"), Toast.LENGTH_LONG).show(),
                error -> Toast.makeText(DetailActivity.this, "Error en suscripción", Toast.LENGTH_SHORT).show()
        );

        queue.add(request);
    }

    private void descargarParche() {
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(mision.getPatch_img()));
        request.setTitle("Descargando parche " + mision.getMision());
        request.setDescription("Guardando imagen...");
        request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, mision.getMision() + "_patch.png");
        request.setAllowedOverMetered(true);

        DownloadManager dm = (DownloadManager) getSystemService(Context.DOWNLOAD_SERVICE);
        if (dm != null) {
            dm.enqueue(request);
            Toast.makeText(this, "Descarga iniciada...", Toast.LENGTH_SHORT).show();
        }
    }
}
