# Evaluación Semana 10 – Proyecto Android

Este repositorio contiene el desarrollo de una aplicación Android que accede a la ubicación del usuario y muestra un mapa interactivo. El proyecto incluye un análisis dinámico de seguridad realizado mediante captura de logs (`adb logcat`) en un dispositivo físico.

## Descripción de mi proyecto

La aplicación permite:

- Solicitar permisos de ubicación (`ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION`)
- Mostrar la ubicación actual del usuario en un mapa
- Interactuar con el mapa (zoom, clic largo, movimiento)
- Navegar entre actividades (`MainActivity`, `MapActivity`)

## Vulnerabilidades identificadas

Durante el análisis dinámico se detectaron las siguientes observaciones:

- **Advertencias de ejecución en segundo plano:** El sistema bloqueó intents relacionados con la instalación del paquete, generados por otras apps como Snaptube y Facebook App Manager.
- **Errores de carga de clases:** Se detectó un conflicto de tipo `ClassLoader Context mismatch` y clases duplicadas en archivos OAT (`IconCompatParcelizer`).
- **Problemas de sincronización gráfica:** Se registró un error de animación en `MapActivity` (`No local sync point found`).
- **Forzado de cierre por el sistema:** El proceso fue detenido por el sistema (`Killing process`) y la tarea fue eliminada (`remove task`), posiblemente por políticas de ejecución en segundo plano.

## Mejoras implementadas

- Se revisó el `AndroidManifest.xml` para asegurar que los permisos estén correctamente declarados.
- Se verificó que las actividades estén bien definidas y que el flujo de navegación sea coherente.
- Se documentó el comportamiento de la app en tiempo de ejecución para facilitar futuras auditorías.
- Se capturaron logs filtrados por actividad (`MapActivity`) para identificar eventos clave y errores.

## Ejecución segura de la aplicación

Para ejecutar la aplicación de forma segura:

1. **Instala Android Studio** y abre el proyecto.
2. **Conecta un dispositivo físico o emulador de android studio** y (si se hace desde telefono: habilita la depuración USB) .
3. **Ejecuta la app desde Android Studio** y verifica que los permisos de ubicación sean solicitados correctamente.
4. **Captura los logs** con el siguiente comando en PowerShell:

```powershell
cd $env:LOCALAPPDATA\Android\Sdk\platform-tools
.\adb -s ZY326TMZLD logcat -v time | Select-String "MapActivity" > "$env:USERPROFILE\Desktop\analisis_dinamico.txt"
