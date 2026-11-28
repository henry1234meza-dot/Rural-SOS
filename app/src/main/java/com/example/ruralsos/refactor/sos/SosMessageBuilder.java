package com.example.ruralsos.refactor.sos;

/** Responsabilidad única: construir el texto humano de una alerta SOS. */
public final class SosMessageBuilder {
    private SosMessageBuilder() {}

    public static String construir(String nombre, String dni, String sangre, String alergia,
                                   String medicamentos, String antecedentes, String lat, String lon) {
        String coord = (!vacio(lat) && !vacio(lon)) ? lat + "," + lon : "No disponible";
        String mapa = (!vacio(lat) && !vacio(lon)) ? "https://maps.google.com/?q=" + lat + "," + lon : "No disponible";
        String alergiaTexto = (alergia == null || alergia.trim().isEmpty() ||
                alergia.equalsIgnoreCase("NO") || alergia.equalsIgnoreCase("Ninguna"))
                ? "NO" : "SI - " + alergia;

        return "SOS RURALSOS - NECESITO AYUDA\n" +
                "Nombre: " + nombre + "\n" +
                "DNI: " + dni + "\n" +
                "Sangre: " + sangre + "\n" +
                "Alergia: " + alergiaTexto + "\n" +
                "Medicamentos: " + medicamentos + "\n" +
                "Antecedentes: " + antecedentes + "\n" +
                "UBICACIÓN (Google Maps): " + mapa + "\n" +
                "GPS: " + coord;
    }

    private static boolean vacio(String s) { return s == null || s.isEmpty(); }
}
