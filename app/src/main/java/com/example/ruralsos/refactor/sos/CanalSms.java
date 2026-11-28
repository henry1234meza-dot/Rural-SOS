package com.example.ruralsos.refactor.sos;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.telephony.SmsManager;
import java.util.ArrayList;
import com.example.ruralsos.refactor.system.ServicioMovilService;

/** Estrategia concreta de envío por SMS. */
public class CanalSms implements CanalEnvioSOS {
    private final SosRepository repository;

    public CanalSms(SosRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean disponible(Context context) {
        boolean permisoSms = Build.VERSION.SDK_INT < 23 ||
                context.checkSelfPermission(Manifest.permission.SEND_SMS) == PackageManager.PERMISSION_GRANTED;
        return permisoSms && ServicioMovilService.haySenal(context);
    }

    @Override
    public ResultadoEnvioSOS enviar(Context context, String mensaje, long historialId, String lat, String lon) {
        if (!disponible(context)) return new ResultadoEnvioSOS(getNombre(), 0, false);

        int enviados = 0;
        SmsManager sms = SmsManager.getDefault();
        for (String[] contacto : repository.listarContactos()) {
            String telefono = contacto[2] == null ? "" : contacto[2].replace(" ", "").replace("-", "");
            if (telefono.isEmpty()) continue;
            try {
                ArrayList<String> partes = sms.divideMessage(mensaje);
                sms.sendMultipartTextMessage(telefono, null, partes, null, null);
                enviados++;
                repository.guardarDetalleEnvio(historialId, contacto[1], telefono, "SOLICITADO");
            } catch (Exception e) {
                repository.guardarDetalleEnvio(historialId, contacto[1], telefono, "FALLIDO");
            }
        }
        return new ResultadoEnvioSOS(getNombre(), enviados, false);
    }

    @Override public String getNombre() { return "SMS"; }
}
