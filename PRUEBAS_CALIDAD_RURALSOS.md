# Pruebas de calidad automatizadas – RuralSOS

Se incorporaron pruebas JUnit para obtener evidencias directamente en Android Studio.

## Pruebas unitarias
Archivo: `app/src/test/java/com/example/ruralsos/QualityUnitTest.java`

Incluye validación de DNI, correo, contraseña, confirmación de contraseña, teléfono, coordenadas GPS, estados SOS y hash de contraseña.

## Pruebas de integración
Archivo: `app/src/test/java/com/example/ruralsos/QualityIntegrationTest.java`

Incluye los flujos: registro completo, rechazo de registro inválido, ubicación + enlace Maps + estado SOS y seguridad de contraseña.

## Cómo ejecutarlas en Android Studio
1. Abrir el proyecto y esperar Gradle Sync.
2. En el panel Project ir a `app > src > test > java > com.example.ruralsos`.
3. Clic derecho sobre `QualityUnitTest` > Run.
4. Repetir con `QualityIntegrationTest`.
5. Para ejecutar todas juntas: clic derecho sobre la carpeta `test` > Run Tests.
6. Tomar captura de la ventana Test Results con los checks verdes para el informe.

También puede ejecutarse desde Terminal con: `gradlew testDebugUnitTest` (Windows: `gradlew.bat testDebugUnitTest`).
