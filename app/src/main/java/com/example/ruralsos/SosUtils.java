package com.example.ruralsos;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.*;
import android.telephony.SmsManager;
import android.telephony.TelephonyManager;
import android.telephony.ServiceState;
import android.Manifest;
import android.content.pm.PackageManager;
import java.util.*;
import com.example.ruralsos.refactor.sos.*;
import com.example.ruralsos.refactor.system.ServicioMovilService;

public class SosUtils {
    public static boolean hayServicioMovil(Context ctx) {
        return ServicioMovilService.haySenal(ctx);
    }

    /** @deprecated La lógica de envío ahora vive en CanalSms (Strategy). */
    @Deprecated
    public static int enviarATodos(Context ctx, DatabaseHelper db, String mensaje, long historialId) {
        ResultadoEnvioSOS r = new CanalSms(new SQLiteSosRepository(db))
                .enviar(ctx, mensaje, historialId, "", "");
        return r.getEnviados();
    }

    public static void linternaSos(Context ctx) {
        if(!ctx.getSharedPreferences("data",0).getBoolean("flash_sos",true)) return;
        try { CameraManager cm=(CameraManager)ctx.getSystemService(Context.CAMERA_SERVICE); String id=null;
            for(String x:cm.getCameraIdList()){ Boolean f=cm.getCameraCharacteristics(x).get(CameraCharacteristics.FLASH_INFO_AVAILABLE); if(Boolean.TRUE.equals(f)){id=x;break;} }
            if(id==null)return; final String cid=id; Handler h=new Handler(Looper.getMainLooper()); long t=0;
            long[] pulses={180,180,180,500,500,500,180,180,180};
            for(int i=0;i<pulses.length;i++){ final boolean on=i%2==0; h.postDelayed(()->{try{cm.setTorchMode(cid,on);}catch(Exception ignored){}},t); t+=pulses[i]; }
            h.postDelayed(()->{try{cm.setTorchMode(cid,false);}catch(Exception ignored){}},t+100);
        } catch(Exception ignored){}
    }
}
