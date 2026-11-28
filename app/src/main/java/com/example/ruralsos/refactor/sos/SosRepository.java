package com.example.ruralsos.refactor.sos;

import java.util.ArrayList;

public interface SosRepository {
    ArrayList<String[]> listarContactos();
    String[] obtenerDatosMedicos(String correo);
    int obtenerUsuarioIdPorCorreo(String correo);
    long guardarAlerta(int usuarioId, String fecha, String lat, String lon, String mensaje, String estado);
    boolean actualizarAlerta(long historialId, String mensaje, String estado, String lat, String lon);
    long guardarPendiente(String mensaje, String lat, String lon);
    ArrayList<String[]> listarPendientes();
    void marcarIntentoPendiente(int id);
    void eliminarPendiente(int id);
    long guardarDetalleEnvio(long historialId, String contacto, String telefono, String estado);
    void guardarUltimaUbicacion(String correo, String lat, String lon);
    String[] obtenerUltimaUbicacion(String correo);
}
