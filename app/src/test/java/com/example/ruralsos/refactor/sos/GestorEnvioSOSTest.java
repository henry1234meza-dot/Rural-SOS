package com.example.ruralsos.refactor.sos;

import android.content.Context;
import org.junit.Test;
import java.util.Arrays;
import static org.junit.Assert.*;

public class GestorEnvioSOSTest {
    private static class CanalPrueba implements CanalEnvioSOS {
        @Override public boolean disponible(Context context) { return true; }
        @Override public ResultadoEnvioSOS enviar(Context context, String mensaje, long historialId, String lat, String lon) {
            return new ResultadoEnvioSOS("RADIO_PRUEBA", 1, false);
        }
        @Override public String getNombre() { return "RADIO_PRUEBA"; }
    }

    @Test
    public void permiteAgregarNuevoCanalSinModificarGestor() {
        GestorEnvioSOS gestor = new GestorEnvioSOS(Arrays.asList(new CanalPrueba()));
        ResultadoEnvioSOS r = gestor.enviar(null, "SOS", 1L, "", "");
        assertTrue(r.fueEnviado());
        assertEquals("RADIO_PRUEBA", r.getCanal());
    }
}
