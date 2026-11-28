# RuralSOS - Refactorización académica

Esta versión conserva el comportamiento funcional de RuralSOS y reorganiza el código para demostrar principios de diseño y refactorización.

## Refactorizaciones aplicadas

### 1. Envío SOS - OCP + Strategy
Antes, `EnviandoAlertaActivity` decidía directamente el envío SMS y el guardado offline.
Ahora utiliza:
- `CanalEnvioSOS`
- `CanalSms`
- `CanalOffline`
- `GestorEnvioSOS`
- `ResultadoEnvioSOS`

Esto permite agregar un canal nuevo sin modificar `GestorEnvioSOS`.

### 2. Persistencia SOS - DIP / Repository
Se creó:
- `SosRepository`
- `SQLiteSosRepository`

Las clases de envío dependen de una abstracción en vez de depender directamente de `DatabaseHelper`.

### 3. Construcción del mensaje - SRP
Se creó `SosMessageBuilder`, encargado únicamente de construir el contenido humano del SOS y el enlace de Google Maps.

### 4. Permisos - DRY
Se creó `PermisosRuralSOS` como fuente única para consultar los permisos faltantes.
`RegistroUsuarioActivity` y `ConsentimientoActivity` reutilizan esa clase.

### 5. Semáforo del sistema - SRP + DRY
Se crearon:
- `EstadoSistema`
- `EstadoSistemaService`
- `ServicioMovilService`

`PrincipalActivity` deja de contener toda la lógica de evaluación de red móvil, Internet, GPS, modo offline y satélite.

### 6. Reintento SOS
`SosRetryManager` ahora utiliza `SosRepository` y `CanalSms` en lugar de crear y coordinar directamente toda la lógica de persistencia/envío.

## Evidencias recomendadas DESPUÉS
1. `refactor/sos/CanalEnvioSOS.java`
2. `refactor/sos/GestorEnvioSOS.java`
3. `refactor/sos/CanalSms.java` y `CanalOffline.java`
4. `refactor/sos/SosRepository.java` y `SQLiteSosRepository.java`
5. Bloque refactorizado de `EnviandoAlertaActivity.java`
6. `refactor/permissions/PermisosRuralSOS.java`
7. `refactor/system/EstadoSistemaService.java`
8. Prueba `GestorEnvioSOSTest.java`, que agrega `RADIO_PRUEBA` sin modificar el gestor.

## Comparación académica
- Antes: Activity/Utils/Retry concentraban decisiones, persistencia y envío.
- Después: responsabilidades separadas y extensibles.
- OCP: nuevos canales sin cambiar el gestor.
- SRP: cada clase tiene una responsabilidad principal.
- DRY: permisos y detección de señal centralizados.
- DIP: lógica SOS depende de `SosRepository`, no de SQLite directamente.
