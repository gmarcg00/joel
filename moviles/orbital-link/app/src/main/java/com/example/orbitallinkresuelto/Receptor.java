package com.example.orbitallinkresuelto;

import static android.content.Context.DOWNLOAD_SERVICE;

import android.app.DownloadManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.widget.Toast;

import androidx.core.app.NotificationCompat;

public class Receptor extends BroadcastReceiver {

    private static final String CHANNEL_ID = "canalNotificacionesOrbital";
    private static final int NOTIFICATION_ID = 1;

    @Override
    public void onReceive(Context context, Intent intent) {

        if (intent.getAction().equals(DownloadManager.ACTION_DOWNLOAD_COMPLETE)) {

            long completedId = intent.getLongExtra(DownloadManager.EXTRA_DOWNLOAD_ID, -1);

            if (completedId != -1) {
                NotificationManager nManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    NotificationChannel nCanal = new NotificationChannel(CHANNEL_ID, "Descargas de OrbitalLink", NotificationManager.IMPORTANCE_DEFAULT);
                    nManager.createNotificationChannel(nCanal);
                }


                DownloadManager manager = (DownloadManager) context.getSystemService(DOWNLOAD_SERVICE);
                Uri archivoUri = manager.getUriForDownloadedFile(completedId);

                PendingIntent nPending = null;

                if (archivoUri != null) {
                    Intent viewIntent = new Intent(Intent.ACTION_VIEW);
                    viewIntent.setDataAndType(archivoUri, "image/*");
                    viewIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

                    // Definir la acción al pulsar la notificación
                    nPending = PendingIntent.getActivity(
                            context,
                            0,
                            viewIntent,
                            PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT
                    );
                }

                //Configurar la apariencia de la notificación
                NotificationCompat.Builder nBuilder = new NotificationCompat.Builder(context, CHANNEL_ID);
                nBuilder.setContentTitle("¡Parche Descargado!");
                nBuilder.setContentText("Haz click para verlo");
                nBuilder.setSmallIcon(R.drawable.ic_launcher_background);
                nBuilder.setAutoCancel(true);
                nBuilder.setContentIntent(nPending);


                //Lanzar la notificación
                nManager.notify(NOTIFICATION_ID, nBuilder.build());
            } else {
                Toast.makeText(context, "Error en la descarga.", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
