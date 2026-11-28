import com.example.ruralsos.refactor.sos.CasosRegresionV2;
public class VerificadorV2 {
 public static void main(String[] args){int ok=0,fail=0;
 try { CasosRegresionV2.canalExitoso(); System.out.println("PASS 01 canalExitoso"); ok++; } catch(Throwable t) { System.out.println("FAIL 01 canalExitoso: "+t); fail++; }
 try { CasosRegresionV2.omiteCanalNoDisponible(); System.out.println("PASS 02 omiteCanalNoDisponible"); ok++; } catch(Throwable t) { System.out.println("FAIL 02 omiteCanalNoDisponible: "+t); fail++; }
 try { CasosRegresionV2.fallbackTrasFallo(); System.out.println("PASS 03 fallbackTrasFallo"); ok++; } catch(Throwable t) { System.out.println("FAIL 03 fallbackTrasFallo: "+t); fail++; }
 try { CasosRegresionV2.noDuplicaTrasExito(); System.out.println("PASS 04 noDuplicaTrasExito"); ok++; } catch(Throwable t) { System.out.println("FAIL 04 noDuplicaTrasExito: "+t); fail++; }
 try { CasosRegresionV2.pendienteNoEsEnviado(); System.out.println("PASS 05 pendienteNoEsEnviado"); ok++; } catch(Throwable t) { System.out.println("FAIL 05 pendienteNoEsEnviado: "+t); fail++; }
 try { CasosRegresionV2.pendienteDetieneOtrosCanales(); System.out.println("PASS 06 pendienteDetieneOtrosCanales"); ok++; } catch(Throwable t) { System.out.println("FAIL 06 pendienteDetieneOtrosCanales: "+t); fail++; }
 try { CasosRegresionV2.colaComoRespaldo(); System.out.println("PASS 07 colaComoRespaldo"); ok++; } catch(Throwable t) { System.out.println("FAIL 07 colaComoRespaldo: "+t); fail++; }
 try { CasosRegresionV2.sinCanales(); System.out.println("PASS 08 sinCanales"); ok++; } catch(Throwable t) { System.out.println("FAIL 08 sinCanales: "+t); fail++; }
 try { CasosRegresionV2.ningunCanalDisponible(); System.out.println("PASS 09 ningunCanalDisponible"); ok++; } catch(Throwable t) { System.out.println("FAIL 09 ningunCanalDisponible: "+t); fail++; }
 try { CasosRegresionV2.falloDeTodosLosCanales(); System.out.println("PASS 10 falloDeTodosLosCanales"); ok++; } catch(Throwable t) { System.out.println("FAIL 10 falloDeTodosLosCanales: "+t); fail++; }
 try { CasosRegresionV2.conservaDatosAlDelegar(); System.out.println("PASS 11 conservaDatosAlDelegar"); ok++; } catch(Throwable t) { System.out.println("FAIL 11 conservaDatosAlDelegar: "+t); fail++; }
 try { CasosRegresionV2.extensibilidadCanalNuevo(); System.out.println("PASS 12 extensibilidadCanalNuevo"); ok++; } catch(Throwable t) { System.out.println("FAIL 12 extensibilidadCanalNuevo: "+t); fail++; }
 try { CasosRegresionV2.mensajeIncluyeUbicacion(); System.out.println("PASS 13 mensajeIncluyeUbicacion"); ok++; } catch(Throwable t) { System.out.println("FAIL 13 mensajeIncluyeUbicacion: "+t); fail++; }
 try { CasosRegresionV2.mensajeSinLatitud(); System.out.println("PASS 14 mensajeSinLatitud"); ok++; } catch(Throwable t) { System.out.println("FAIL 14 mensajeSinLatitud: "+t); fail++; }
 try { CasosRegresionV2.mensajeSinLongitud(); System.out.println("PASS 15 mensajeSinLongitud"); ok++; } catch(Throwable t) { System.out.println("FAIL 15 mensajeSinLongitud: "+t); fail++; }
 try { CasosRegresionV2.mensajeAlergiaPositiva(); System.out.println("PASS 16 mensajeAlergiaPositiva"); ok++; } catch(Throwable t) { System.out.println("FAIL 16 mensajeAlergiaPositiva: "+t); fail++; }
 try { CasosRegresionV2.mensajeAlergiaNegativa(); System.out.println("PASS 17 mensajeAlergiaNegativa"); ok++; } catch(Throwable t) { System.out.println("FAIL 17 mensajeAlergiaNegativa: "+t); fail++; }
 try { CasosRegresionV2.mensajeDatosMedicos(); System.out.println("PASS 18 mensajeDatosMedicos"); ok++; } catch(Throwable t) { System.out.println("FAIL 18 mensajeDatosMedicos: "+t); fail++; }
 System.out.println("TOTAL="+(ok+fail)+" APROBADAS="+ok+" FALLIDAS="+fail); if(fail!=0 || ok!=18)System.exit(1);
 }
}
