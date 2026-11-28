package com.example.ruralsos.refactor.sos;

import android.content.Context;
import java.util.List;

/**
 * Contexto Strategy. No conoce cómo funciona cada canal; solo delega.
 * Permite agregar nuevos canales sin modificar esta clase (OCP).
 */
public class GestorEnvioSOS {
    private final List<CanalEnvioSOS> canales;

    public GestorEnvioSOS(List<CanalEnvioSOS> canales) {
        this.canales = canales;
    }

    public ResultadoEnvioSOS enviar(Context context, String mensaje, long historialId, String lat, String lon) {
        for (CanalEnvioSOS canal : canales) {
            if (!canal.disponible(context)) continue;
            ResultadoEnvioSOS resultado = canal.enviar(context, mensaje, historialId, lat, lon);
            if (resultado.fueEnviado() || resultado.isPendiente()) return resultado;
        }
        return new ResultadoEnvioSOS("NO_DISPONIBLE", 0, false);
    }
}
