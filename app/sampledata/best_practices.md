# Best Practices Implementadas en mi proyecto

Este documento detalla las buenas prácticas de seguridad aplicadas en la aplicación PRUEBAGPS_final.apk, con el objetivo de mitigar riesgos comunes y fortalecer la protección de datos.

El formato de cada punto será el siguiente:

- **Descripción:** Descripción de la práctica a realizar/realizada.
- **Impacto:** Utilidad o función que tendrá la implementación de la buena práctica.
- **Estado:** Estado actual de la implementación dentro del proyecto, considerando si es aplicable ahora o en una futura escalabilidad.


## Buenas prácticas implementadas en el proyecto actual

### 1. Comunicación segura (HTTPS)

- **Descripción:** Toda comunicación con servidores externos se realiza mediante HTTPS.
- **Impacto:** Previene ataques de intermediario (MITM) y protege la integridad de los datos transmitidos.
- **Estado:** Verificado en el código fuente.

### 2. Desactivación de depuración en producción

- **Descripción:** Se eliminará la propiedad `android:debuggable=true` en la versión final.
- **Impacto:** Evita que terceros puedan depurar la app y acceder a clases internas.
- **Estado:** Detectado en análisis estático, pendiente de corrección.

### 3. Firma con certificado válido

- **Descripción:** La app será firmada con un certificado de producción antes de su distribución.
- **Impacto:** Garantiza autenticidad y evita que otras apps interactúen con componentes protegidos.
- **Estado:** Detectado certificado de depuración, se corregirá antes del despliegue.

### 4. Verificación de permisos en tiempo de ejecución

- **Descripción:** La app verifica si el permiso `ACCESS_FINE_LOCATION` ha sido concedido antes de acceder a la ubicación.
- **Impacto:** Previene errores de ejecución y respeta la privacidad del usuario.
- **Estado:** Implementado correctamente en `MapCameraActivity.java`.



## Buenas prácticas planificadas según la escalabilidad del proyecto

### 5. Cifrado de datos sensibles

- **Descripción:** Se implementará cifrado para cualquier dato sensible almacenado localmente o transmitido.
- **Impacto:** Protege la información del usuario en caso de acceso no autorizado al dispositivo o a la red.
- **Estado:** En proceso de implementación.

### 6. Validación y sanitización de entradas

- **Descripción:** Se validarán todas las entradas del usuario para evitar inyecciones de código o datos maliciosos.
- **Impacto:** Previene ataques como SQL Injection, XSS y corrupción de datos.
- **Estado:** Visto como práctica a implementar tomando en cuenta la escalabilidad del proyecto.
