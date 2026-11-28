# RuralSOS

Aplicación Android para el reporte de emergencias médicas y la localización de usuarios en
comunidades rurales (Chilimpampa Baja, Cajamarca).

**Equipo:** Alvarado Meza Henry · Cachay Terrones Edwin Dante · Cueva Chilón Carlos
**Curso:** Evolución y Configuración de Software — UPN 2026-2

## Versión actual
v2.0.0 — ver [CHANGELOG.md](CHANGELOG.md) y la pestaña *Releases*.

## Compilar y probar
```bash
./gradlew :app:testDebugUnitTest   # pruebas JUnit
./gradlew :app:assembleDebug       # APK debug
```
La clave de Google Maps **no** se versiona. Agregue en `local.properties`:
```
MAPS_API_KEY=su_clave
```

## Gestión de la configuración
- Ramas: `main` (protegida) y `fix/` `feature/` `refactor/` `docs/` por solicitud SC-nn.
- Commits: `tipo(SC-nn): descripción` (feat, fix, refactor, test, docs, ci, chore).
- Versiones: SemVer `vMAYOR.MENOR.PARCHE`, etiquetas anotadas y Releases con APK y SHA-256.
- Solicitudes de cambio: [docs/solicitudes](docs/solicitudes) · Actas: [docs/actas](docs/actas)
- Integración continua: [.github/workflows/android-ci.yml](.github/workflows/android-ci.yml)
