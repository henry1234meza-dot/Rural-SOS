package com.example.ruralsos.refactor.permissions;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.ArrayList;

/** Fuente única de verdad para los permisos usados por RuralSOS (DRY). */
public final class PermisosRuralSOS {
    private PermisosRuralSOS() {}

    public static ArrayList<String> faltantes(Context context) {
        ArrayList<String> permisos = new ArrayList<>();
        agregarSiFalta(context, permisos, Manifest.permission.ACCESS_FINE_LOCATION);
        agregarSiFalta(context, permisos, Manifest.permission.SEND_SMS);
        agregarSiFalta(context, permisos, Manifest.permission.RECEIVE_SMS);
        agregarSiFalta(context, permisos, Manifest.permission.READ_CONTACTS);
        agregarSiFalta(context, permisos, Manifest.permission.CAMERA);
        agregarSiFalta(context, permisos, Manifest.permission.READ_PHONE_STATE);
        if (Build.VERSION.SDK_INT >= 33) agregarSiFalta(context, permisos, Manifest.permission.POST_NOTIFICATIONS);
        return permisos;
    }

    private static void agregarSiFalta(Context context, ArrayList<String> lista, String permiso) {
        if (Build.VERSION.SDK_INT >= 23 && context.checkSelfPermission(permiso) != PackageManager.PERMISSION_GRANTED) {
            lista.add(permiso);
        }
    }
}
