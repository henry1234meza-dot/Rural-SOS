# Evidencias sugeridas DESPUÉS de la refactorización

1. **CanalEnvioSOS.java**  
   Título: *Interfaz común para estrategias de envío SOS aplicando OCP y Strategy.*

2. **GestorEnvioSOS.java**  
   Título: *Gestor de envío SOS después de la refactorización.*  
   Debe verse el `for` que recorre `CanalEnvioSOS` y delega el envío.

3. **CanalSms.java + CanalOffline.java**  
   Título: *Separación de los canales SMS y offline en clases independientes.*

4. **SosRepository.java + SQLiteSosRepository.java**  
   Título: *Abstracción de la persistencia mediante Repository y DIP.*

5. **EnviandoAlertaActivity.java**, bloque donde se crean los canales y se llama a `GestorEnvioSOS`.  
   Título: *Código simplificado de EnviandoAlertaActivity después de la refactorización.*

6. **PermisosRuralSOS.java** y una captura de `RegistroUsuarioActivity` usando `PermisosRuralSOS.faltantes(this)`.  
   Título: *Eliminación de código repetido en la gestión de permisos mediante DRY.*

7. **EstadoSistemaService.java** y `PrincipalActivity` usando `EstadoSistemaService`.  
   Título: *Separación de la lógica del semáforo del sistema aplicando SRP.*

8. **SosRetryManager.java** utilizando `SosRepository`, `CanalSms` y `SosNotificationService`.  
   Título: *Lógica de reintento SOS después de reducir el acoplamiento.*

9. **GestorEnvioSOSTest.java**  
   Título: *Prueba de extensibilidad: incorporación del canal RADIO_PRUEBA sin modificar GestorEnvioSOS.*

10. Ejecutar RuralSOS y probar: con señal, sin señal/modo avión y recuperación de señal.  
    Título: *Pruebas funcionales después de la refactorización.*
