package com.example.ruralsos.refactor.sos;

import org.junit.Test;
import static org.junit.Assert.*;

public class SosMessageBuilderTest {
    @Test
    public void construyeMensajeConLinkGoogleMaps() {
        String m = SosMessageBuilder.construir(
                "Carlos", "70000000", "O+", "NO", "Ninguno", "Ninguno",
                "-7.14", "-78.52");
        assertTrue(m.contains("Nombre: Carlos"));
        assertTrue(m.contains("https://maps.google.com/?q=-7.14,-78.52"));
        assertTrue(m.contains("GPS: -7.14,-78.52"));
    }

    @Test
    public void usaNoDisponibleCuandoNoHayGps() {
        String m = SosMessageBuilder.construir(
                "Carlos", "70000000", "O+", "NO", "Ninguno", "Ninguno", "", "");
        assertTrue(m.contains("UBICACIÓN (Google Maps): No disponible"));
        assertTrue(m.contains("GPS: No disponible"));
    }
}
