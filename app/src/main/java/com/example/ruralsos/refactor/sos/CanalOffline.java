package com.example.ruralsos.refactor.sos;

import android.content.Context;
import com.example.ruralsos.SosRetryManager;

/** Estrategia de respaldo: persiste el SOS para un reintento posterior. */
public class CanalOffline implements CanalEnvioSOS {
    private final SosRepository repository;

    public CanalOffline(SosRepository repository) {
        this.repository = repository;
    }

    @Override public boolean disponible(Context context) { return true; }

    @Override
    public ResultadoEnvioSOS enviar(Context context, String mensaje, long historialId, String lat, String lon) {
        repository.guardarPendiente(mensaje, lat, lon);
        SosRetryManager.programarReintento(context);
        return new ResultadoEnvioSOS(getNombre(), 0, true);
    }

    @Override public String getNombre() { return "OFFLINE"; }
}
