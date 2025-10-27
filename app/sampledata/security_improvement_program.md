# Programa de Mejora de Seguridad

Este documento presenta el plan estructurado para evaluar y mejorar la seguridad de la aplicación PRUEBAGPS.apk, considerando tanto el estado actual como futuras versiones.

## 1. Revisión periódica de seguridad

- **Descripción:** Se realizará una revisión de seguridad cada vez que se actualice el código o se agregue una nueva funcionalidad.
- **Objetivo:** Detectar vulnerabilidades nuevas y mantener buenas prácticas actualizadas.
- **Frecuencia:** Cada entrega o iteración del proyecto.

## 2. Métricas clave

- Permisos peligrosos utilizados
- Configuraciones inseguras en el manifiesto
- Uso de certificados válidos
- Presencia de código de depuración
- Validación de entradas del usuario


## 3. Plan de acción

### Acciones aplicadas en el proyecto actual 

- Eliminar `android:debuggable=true` en producción.
- Firmar la app con certificado válido.
- Desactivar `allowBackup=true`. *(Se ha desactivado y dejado en `"false"` — comprobar en `AndroidManifest.xml`)*.
- Mantener comunicación segura mediante HTTPS.



### Acciones planificadas según la escalabilidad del proyecto

- Validar entradas en formularios futuros *(pensando en un posible registro de usuario)*.
- Implementar autenticación si se agregan usuarios.

## 4. Herramientas utilizadas

- **MobSF (Mobile Security Framework):** Para análisis estático y dinámico.
- **Android Studio:** Para revisión de código y configuración de seguridad.
