package com.example.ruralsos;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.work.BackoffPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;

import java.util.concurrent.TimeUnit;

import com.example.ruralsos.refactor.sos.*;

public class SosRetryManager {
    private static final String UNIQUE_WORK = "ruralsos_sos_pending_retry";

    /**
     * Reintenta todos los SOS almacenados en SQLite.
     * synchronized evita dos reintentos simultáneos desde Activity/Worker.
     */
    public static synchronized int reintentar(Context ctx) {
        if (Build.VERSION.SDK_INT >= 23
                && ctx.checkSelfPermission(Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED) {
            return 0;
        }

        SosRepository repository = new SQLiteSosRepository(ctx);
        CanalSms canalSms = new CanalSms(repository);
        int enviados = 0;

        // Si todavía no volvió la cobertura celular, dejamos intacta la cola.
        if (!canalSms.disponible(ctx)) {
            return 0;
        }

        for (String[] p : repository.listarPendientes()) {
            int id = Integer.parseInt(p[0]);
            repository.marcarIntentoPendiente(id);

            long h = repository.guardarAlerta(
                    0,
                    new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm", java.util.Locale.getDefault())
                            .format(new java.util.Date()),
                    p[2], p[3], p[1], "REINTENTO"
            );

            ResultadoEnvioSOS resultado = canalSms.enviar(ctx, p[1], h, p[2], p[3]);
            if (resultado.fueEnviado()) {
                repository.eliminarPendiente(id);
                enviados += resultado.getEnviados();
            }
        }

        if (enviados > 0) {
            SosNotificationService.notificarEnvioAutomatico(ctx, enviados);
        }
        return enviados;
    }

    public static boolean hayPendientes(Context ctx) {
        try {
            return !new SQLiteSosRepository(ctx).listarPendientes().isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Deja una tarea persistente en Android. Si no hay señal, WorkManager
     * vuelve a intentar con backoff incluso si RuralSOS queda en segundo plano.
     */
    public static void programarReintento(Context ctx) {
        OneTimeWorkRequest work = new OneTimeWorkRequest.Builder(SosRetryWorker.class)
                .setBackoffCriteria(BackoffPolicy.LINEAR, 10, TimeUnit.SECONDS)
                .build();

        WorkManager.getInstance(ctx.getApplicationContext())
                .enqueueUniqueWork(UNIQUE_WORK, ExistingWorkPolicy.REPLACE, work);
    }

    /**
     * Cuando detectamos que volvió una red/señal, lanzamos un intento inmediato.
     */
    public static void reintentarAhoraAsync(Context ctx) {
        Context app = ctx.getApplicationContext();
        new Thread(() -> {
            int enviados = reintentar(app);
            if (enviados == 0 && hayPendientes(app)) {
                programarReintento(app);
            }
        }).start();
    }

}
