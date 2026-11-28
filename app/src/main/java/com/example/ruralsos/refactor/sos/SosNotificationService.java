package com.example.ruralsos.refactor.sos;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.core.app.NotificationCompat;

/** Responsabilidad única: notificar resultados del reenvío automático. */
public final class SosNotificationService {
    private SosNotificationService() {}

    public static void notificarEnvioAutomatico(Context context, int enviados) {
        try {
            if (Build.VERSION.SDK_INT >= 33 &&
                    context.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                return;
            }
            NotificationManager nm = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
            if (nm == null) return;

            String channel = "ruralsos_retry";
            if (Build.VERSION.SDK_INT >= 26) {
                NotificationChannel nc = new NotificationChannel(
                        channel, "Reenvío automático SOS", NotificationManager.IMPORTANCE_HIGH);
                nm.createNotificationChannel(nc);
            }

            NotificationCompat.Builder b = new NotificationCompat.Builder(context, channel)
                    .setSmallIcon(android.R.drawable.ic_dialog_info)
                    .setContentTitle("RuralSOS")
                    .setContentText("SOS pendiente enviado automáticamente a " + enviados + " contacto(s).")
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setAutoCancel(true);
            nm.notify(1818, b.build());
        } catch (Exception ignored) {}
    }
}
