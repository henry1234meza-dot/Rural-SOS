package com.example.ruralsos.refactor.sos;
import android.content.Context;
import java.util.Arrays;
import java.util.Objects;
/** Casos compartidos por JUnit y el verificador JVM independiente. */
public final class CasosRegresionV2 {
    private static void yes(boolean v){if(!v)throw new AssertionError("Se esperaba verdadero");}
    private static void no(boolean v){yes(!v);}
    private static void eq(Object e,Object a){if(!Objects.equals(e,a))throw new AssertionError("Esperado: "+e+"; obtenido: "+a);}
    private static class Fake implements CanalEnvioSOS {
        final boolean available,pending; final int sent; int calls; String message,lat,lon; long id;
        Fake(boolean a,int s,boolean p){available=a;sent=s;pending=p;}
        public boolean disponible(Context c){return available;}
        public String getNombre(){return "FAKE";}
        public ResultadoEnvioSOS enviar(Context c,String m,long i,String la,String lo){calls++;message=m;id=i;lat=la;lon=lo;return new ResultadoEnvioSOS(getNombre(),sent,pending);}
    }
    private static ResultadoEnvioSOS run(CanalEnvioSOS... c){return new GestorEnvioSOS(Arrays.asList(c)).enviar(null,"SOS de prueba",42L,"-7.14","-78.52");}
    private static String msg(String a,String lat,String lon){return SosMessageBuilder.construir("Usuario de prueba","00000000","O+",a,"Ninguno","Ninguno",lat,lon);}
    public static void canalExitoso() { Fake a = new Fake(true, 2, false); ResultadoEnvioSOS r = run(a); eq(2,r.getEnviados()); yes(r.fueEnviado()); eq("FAKE",r.getCanal()); }
    public static void omiteCanalNoDisponible() { Fake a=new Fake(false,1,false), b=new Fake(true,1,false); run(a,b); eq(0,a.calls); eq(1,b.calls); }
    public static void fallbackTrasFallo() { Fake a=new Fake(true,0,false), b=new Fake(true,1,false); ResultadoEnvioSOS r=run(a,b); yes(r.fueEnviado()); eq(1,a.calls); eq(1,b.calls); }
    public static void noDuplicaTrasExito() { Fake a=new Fake(true,1,false), b=new Fake(true,1,false); run(a,b); eq(1,a.calls); eq(0,b.calls); }
    public static void pendienteNoEsEnviado() { ResultadoEnvioSOS r=run(new Fake(true,0,true)); yes(r.isPendiente()); no(r.fueEnviado()); eq(0,r.getEnviados()); }
    public static void pendienteDetieneOtrosCanales() { Fake a=new Fake(true,0,true), b=new Fake(true,1,false); run(a,b); eq(0,b.calls); }
    public static void colaComoRespaldo() { Fake sms=new Fake(false,1,false), offline=new Fake(true,0,true); ResultadoEnvioSOS r=run(sms,offline); yes(r.isPendiente()); eq(0,sms.calls); eq(1,offline.calls); }
    public static void sinCanales() { ResultadoEnvioSOS r=run(); eq("NO_DISPONIBLE",r.getCanal()); no(r.fueEnviado()); no(r.isPendiente()); }
    public static void ningunCanalDisponible() { Fake a=new Fake(false,1,false), b=new Fake(false,1,false); ResultadoEnvioSOS r=run(a,b); eq("NO_DISPONIBLE",r.getCanal()); eq(0,a.calls+b.calls); }
    public static void falloDeTodosLosCanales() { ResultadoEnvioSOS r=run(new Fake(true,0,false),new Fake(true,0,false)); eq("NO_DISPONIBLE",r.getCanal()); no(r.fueEnviado()); }
    public static void conservaDatosAlDelegar() { Fake a=new Fake(true,1,false); run(a); eq("SOS de prueba",a.message); eq(42L,a.id); eq("-7.14",a.lat); eq("-78.52",a.lon); }
    public static void extensibilidadCanalNuevo() { CanalEnvioSOS radio=new Fake(true,1,false){ @Override public String getNombre(){return "RADIO";} }; eq("RADIO",run(radio).getCanal()); }
    public static void mensajeIncluyeUbicacion() { String m=msg("NO","-7.14","-78.52"); yes(m.contains("https://maps.google.com/?q=-7.14,-78.52")); yes(m.contains("GPS: -7.14,-78.52")); }
    public static void mensajeSinLatitud() { String m=msg("NO","","-78.52"); yes(m.contains("GPS: No disponible")); no(m.contains("https://maps.google.com")); }
    public static void mensajeSinLongitud() { String m=msg("NO","-7.14",null); yes(m.contains("GPS: No disponible")); no(m.contains("https://maps.google.com")); }
    public static void mensajeAlergiaPositiva() { yes(msg("Penicilina","","").contains("Alergia: SI - Penicilina")); }
    public static void mensajeAlergiaNegativa() { for(String a:new String[]{null,"","NO","Ninguna","no"}) yes(msg(a,"","").contains("Alergia: NO\n")); }
    public static void mensajeDatosMedicos() { String m=msg("NO","",""); for(String s:new String[]{"SOS RURALSOS - NECESITO AYUDA","Nombre: Usuario de prueba","DNI: 00000000","Sangre: O+","Medicamentos: Ninguno","Antecedentes: Ninguno"}) yes(m.contains(s)); }
}
