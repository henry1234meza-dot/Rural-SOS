package com.example.ruralsos.refactor.sos;

import android.content.Context;
import com.example.ruralsos.DatabaseHelper;
import java.util.ArrayList;

public class SQLiteSosRepository implements SosRepository {
    private final DatabaseHelper db;

    public SQLiteSosRepository(Context context) {
        this(new DatabaseHelper(context.getApplicationContext()));
    }

    public SQLiteSosRepository(DatabaseHelper db) {
        this.db = db;
    }

    @Override public ArrayList<String[]> listarContactos() { return db.listarContactos(); }
    @Override public String[] obtenerDatosMedicos(String correo) { return db.obtenerDatosMedicos(correo); }
    @Override public int obtenerUsuarioIdPorCorreo(String correo) { return db.obtenerUsuarioIdPorCorreo(correo); }
    @Override public long guardarAlerta(int usuarioId, String fecha, String lat, String lon, String mensaje, String estado) {
        return db.guardarAlertaSOS(usuarioId, fecha, lat, lon, "", mensaje, estado);
    }
    @Override public boolean actualizarAlerta(long historialId, String mensaje, String estado, String lat, String lon) {
        return db.actualizarAlertaSOS(historialId, mensaje, estado, lat, lon);
    }
    @Override public long guardarPendiente(String mensaje, String lat, String lon) { return db.guardarSosPendiente(mensaje, lat, lon); }
    @Override public ArrayList<String[]> listarPendientes() { return db.listarSosPendientes(); }
    @Override public void marcarIntentoPendiente(int id) { db.marcarIntentoPendiente(id); }
    @Override public void eliminarPendiente(int id) { db.eliminarSosPendiente(id); }
    @Override public long guardarDetalleEnvio(long historialId, String contacto, String telefono, String estado) {
        return db.guardarDetalleEnvio(historialId, contacto, telefono, estado);
    }
    @Override public void guardarUltimaUbicacion(String correo, String lat, String lon) { db.guardarUltimaUbicacion(correo, lat, lon); }
    @Override public String[] obtenerUltimaUbicacion(String correo) { return db.obtenerUltimaUbicacionGuardada(correo); }
}
