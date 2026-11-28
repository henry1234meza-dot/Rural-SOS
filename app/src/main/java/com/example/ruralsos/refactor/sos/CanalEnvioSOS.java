package com.example.ruralsos.refactor.sos;

import android.content.Context;

public interface CanalEnvioSOS {
    boolean disponible(Context context);
    ResultadoEnvioSOS enviar(Context context, String mensaje, long historialId, String lat, String lon);
    String getNombre();
}
