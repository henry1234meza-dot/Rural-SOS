package com.example.ruralsos.refactor.system;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.telephony.ServiceState;
import android.telephony.TelephonyManager;
import com.example.ruralsos.refactor.sos.SQLiteSosRepository;

/** Responsabilidad única: evaluar estados de conectividad sin manipular la UI. */
public final class EstadoSistemaService {
    private EstadoSistemaService() {}

    public static EstadoSistema redMovil(Context context) {
        if (!ServicioMovilService.tienePermiso(context)) return naranja("Red móvil: Permiso pendiente");
        return ServicioMovilService.haySenal(context)
                ? verde("Red móvil: Con señal") : rojo("Red móvil: Sin señal");
    }

    public static EstadoSistema internet(Context context) {
        try {
            ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
            Network n = cm == null ? null : cm.getActiveNetwork();
            NetworkCapabilities c = (cm == null || n == null) ? null : cm.getNetworkCapabilities(n);
            if (c == null || !c.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)) return rojo("Internet: Sin conexión");
            if (!c.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)) return naranja("Internet: Limitado");
            return verde("Internet: Conectado");
        } catch (Exception e) { return rojo("Internet: Sin conexión"); }
    }

    public static EstadoSistema gps(Context context) {
        boolean fine = Build.VERSION.SDK_INT < 23 || context.checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED;
        boolean coarse = Build.VERSION.SDK_INT < 23 || context.checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED;
        try {
            LocationManager lm = (LocationManager) context.getSystemService(Context.LOCATION_SERVICE);
            boolean activo = lm != null && (lm.isProviderEnabled(LocationManager.GPS_PROVIDER) || lm.isProviderEnabled(LocationManager.NETWORK_PROVIDER));
            if (activo && (fine || coarse)) return verde("GPS: Activo");
            if (activo) return naranja("GPS: Permiso pendiente");
        } catch (Exception ignored) {}
        return rojo("GPS: Desactivado");
    }

    public static EstadoSistema offline(Context context) {
        boolean sms = Build.VERSION.SDK_INT < 23 || context.checkSelfPermission(Manifest.permission.SEND_SMS) == PackageManager.PERMISSION_GRANTED;
        int contactos = 0;
        try { contactos = new SQLiteSosRepository(context).listarContactos().size(); } catch (Exception ignored) {}
        if (sms && contactos > 0) return verde("Modo offline SOS: Listo");
        if (sms) return naranja("Modo offline SOS: Faltan contactos SOS");
        return rojo("Modo offline SOS: Permiso SMS faltante");
    }

    public static EstadoSistema satelite(Context context) {
        if (Build.VERSION.SDK_INT < 35) return rojo("Satélite: Detección no compatible");
        if (context.checkSelfPermission(Manifest.permission.READ_PHONE_STATE) != PackageManager.PERMISSION_GRANTED)
            return naranja("Satélite: Permiso pendiente");
        try {
            TelephonyManager tm = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
            ServiceState state = tm == null ? null : tm.getServiceState();
            boolean sat = false;
            if (state != null) {
                java.lang.reflect.Method method = ServiceState.class.getMethod("isUsingNonTerrestrialNetwork");
                Object result = method.invoke(state);
                sat = result instanceof Boolean && (Boolean) result;
            }
            return sat ? verde("Satélite: Conectado") : rojo("Satélite: No conectado");
        } catch (NoSuchMethodException e) { return rojo("Satélite: Detección no compatible"); }
        catch (Exception e) { return rojo("Satélite: No disponible"); }
    }

    private static EstadoSistema verde(String t) { return new EstadoSistema(t, Color.parseColor("#2E7D32")); }
    private static EstadoSistema naranja(String t) { return new EstadoSistema(t, Color.parseColor("#FB8C00")); }
    private static EstadoSistema rojo(String t) { return new EstadoSistema(t, Color.parseColor("#E53935")); }
}
