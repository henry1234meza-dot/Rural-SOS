# RuralSOS V2 — entrega T2
Proyecto Android Java original con 18 pruebas nuevas de regresión y 22 existentes (40 esperadas en total). No se reemplazó la aplicación. V2 es la denominación académica; se conservan los metadatos de instalación originales.

## Android Studio (Windows)
1. Extraer el ZIP y abrir esta carpeta (contiene settings.gradle). Usar JDK 17 y Android SDK 35. Sincronizar Gradle; se necesita Internet para la primera descarga.
2. Ejecutar`.\gradlew.bat :app:testDebugUnitTest` en la terminal. Para mostrar solo las 18 nuevas:`.\gradlew.bat :app:testDebugUnitTest --tests "com.example.ruralsos.refactor.sos.RegresionRuralSOSV2Test"`.
3. Para el informe completo de 40 pruebas ejecutar nuevamente sin filtro. Abrir app/build/reports/tests/testDebugUnitTest/index.html.`python tools/verificar_reportes.py` valida el reporte completo.
4. Compilar`.\gradlew.bat :app:assembleDebug`; APK en app/build/outputs/apk/debug/.
5. La clave de Maps que venía incrustada se retiró por seguridad antes de publicar el repositorio. Configurar una clave autorizada/restringida en local.properties (`MAPS_API_KEY=...`) o como variable de entorno. No subirla. Sin clave, el mapa embebido puede no cargar; los enlaces de ubicación no dependen de ella. La clave previa debe rotarse si fue expuesta.

## GitHub Actions
Crear repositorio privado, subir la raíz (incluye .github/workflows/android-ci.yml y gradle/wrapper). No incluir local.properties, claves ni datos personales. Antes de publicar revisar el código de emparejamiento HMAC de demostración y reemplazarlo por uno propio en emisor/receptor. En Actions seleccionar RuralSOS V2 - CI y Run workflow (archivo en rama predeterminada). Esperar resultados. La comprobación exige 18 nuevas y al menos 22 antiguas, ninguna omitida/fallida. Descargar Reporte-JUnit y APK debug. Capturar la ejecución real con el commit. Crear etiqueta v2.0.0 únicamente tras revisión/aprobación del equipo, por ejemplo`git tag -a v2.0.0 -m "RuralSOS V2"` y`git push origin v2.0.0`.

## Verificación local independiente
`python tools/verificar_jvm.py` ejecuta los mismos 18 casos nuevos directamente contra las clases Java reales. Usa un tipo Context vacío exclusivamente para compilar; los canales simulados no llaman Android. No es JUnit ni una compilación APK. La evidencia local está en evidencias/. El pipeline GitHub y las pruebas Android completas deben ejecutarse en un entorno con SDK y dependencias. No se demuestra SMS físico, persistencia real, GPS real ni recepción de alertas.

## Exposición
Mostrar los archivos GestorEnvioSOS.java, CanalEnvioSOS.java, SosMessageBuilder.java y RegresionRuralSOSV2Test.java. Explicar Strategy y OCP (canal nuevo), respaldo offline, ausencia de duplicación entre canales y SRP (mensaje). Abrir reporte JUnit, luego Actions y mostrar la ejecución verde real. El envío real por SMS y reintentos con SQLite/WorkManager deben validarse adicionalmente en dispositivos.
