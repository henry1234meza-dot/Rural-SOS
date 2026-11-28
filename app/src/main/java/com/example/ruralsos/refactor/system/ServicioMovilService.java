package com.example.ruralsos.refactor.system;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.telephony.ServiceState;
import android.telephony.TelephonyManager;

/** Fuente única para consultar si existe servicio celular real (DRY). */
public final class ServicioMovilService {
    private ServicioMovilService() {}

    public static boolean tienePermiso(Context context) {
        return Build.VERSION.SDK_INT < 23 ||
                context.checkSelfPermission(Manifest.permission.READ_PHONE_STATE) == PackageManager.PERMISSION_GRANTED;
    }

    public static boolean haySenal(Context context) {
        if (!tienePermiso(context)) return false;
        try {
            TelephonyManager tm = (TelephonyManager) context.getSystemService(Context.TELEPHONY_SERVICE);
            ServiceState st = tm == null ? null : tm.getServiceState();
            return st != null && st.getState() == ServiceState.STATE_IN_SERVICE;
        } catch (Exception e) {
            return false;
        }
    }
}
