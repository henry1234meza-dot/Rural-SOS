# Historial de cambios — RuralSOS

Formato basado en *Keep a Changelog* y versionado semántico (MAYOR.MENOR.PARCHE).
Cada entrada referencia su solicitud de cambio (SC-xx) aprobada por el CCB.

## [Sin publicar]
### Planificado para v2.0.1
- SC-01: validación física en Samsung A54 con SIM (responsable: Carlos); criterio: sin duplicados tras reconexión.
- SC-02: corrección de linterna y sonido del receptor en Samsung A54 / S26.
- SC-04: traducciones completas en quechua de Cajamarca, español e inglés.
- H-07 (auditoría): exigir un código de emparejamiento HMAC propio en emisor y receptor.

### Planificado para v2.1.0
- SC-05 (reformulada): conservar la última ubicación válida con fecha y hora sin Internet.

## [2.0.0] - 2026-11-28
### Cambiado
- SC-07: refactorización de los componentes de emergencia. El envío SOS se delega en
  `GestorEnvioSOS` con estrategias `CanalEnvioSOS` (`CanalSms`, `CanalOffline`) — OCP.
- SC-07: la persistencia se accede mediante el contrato `SosRepository`
  (`SQLiteSosRepository`) en lugar de `DatabaseHelper` directo — DIP.
- SC-07: `SosMessageBuilder`, `EstadoSistemaService` y `SosNotificationService` separan
  responsabilidades — SRP; `PermisosRuralSOS` centraliza permisos — DRY.
- Ajuste de compilación a Gradle 8.9 / AGP 8.7.3.

### Corregido
- SC-01 (lógica): una alerta pendiente ya no se registra como enviada.

### Seguridad
- La clave de Google Maps se retira del código fuente: `BuildConfig.MAPS_API_KEY` se genera
  desde la variable de entorno o `local.properties` (secreto de GitHub `MAPS_API_KEY` en CI). La clave expuesta en versiones anteriores debe rotarse.

### Agregado
- 18 pruebas unitarias de regresión (`RegresionRuralSOSV2Test`); se conservan las 22 pruebas
  anteriores (40 en total). `tools/verificar_reportes.py` valida el conteo en el pipeline y
  `tools/verificar_jvm.py` repite los 18 casos sin Android SDK.
- Pipeline de integración continua `.github/workflows/android-ci.yml`.
- Registro de solicitudes de cambio en `docs/solicitudes/` y actas del CCB en `docs/actas/`.

### Rechazado / diferido (sin cambios en el código)
- SC-03 diferida (consulta RENIEC), SC-06 rechazada (eliminar permisos y consentimiento),
  SC-08 aplazada (comunicación satelital directa).

## [1.0.0] - 2026-10-10
### Línea base inicial (Capstone Project)
- Aplicación Android RuralSOS: registro, consentimiento, datos médicos, contactos de
  emergencia, alerta SOS por SMS con ubicación, centros de salud, orientación y QR médico.
- versionName 16.0 / versionCode 16. Commit `a73b67a`.
