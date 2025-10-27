# Security Tips Implementados

Este documento detalla los consejos de seguridad aplicados en la aplicación PRUEBAGPS_final.apk
enfocados en mitigar amenazas comunes como inyección de código, ataques de red y acceso no autorizado.

Al igual que en "best_practices", se distinguen los tips aplicados actualmente de aquellos pensados para futuras versiones del proyecto (esto tomando en cuenta la naturaleza
del proyecto, nada mas que eso).


## Tips aplicados en el proyecto actual

### 1. Proteccion contra ataques de red (MITM)

- **Descripción:** Toda comunicación con servicios externos se realiza mediante HTTPS.
- **Impacto:** Previene ataques de intermediario (Man-In-The-Middle) y protege la integridad de los datos transmitidos.
- **Estado:** Verificado en el código fuente.

### 2. Validación de permisos en tiempo de ejecución

- **Descripción:** La app verifica si el permiso `ACCESS_FINE_LOCATION` ha sido concedido antes de acceder a la ubicación.
- **Impacto:** Respeta la privacidad del usuario y evita errores de ejecución.
- **Estado:** Implementado correctamente en `MapCameraActivity.java`.

### 3. Eliminación de depuración en producción

- **Descripción:** Se eliminará `android:debuggable=true` en la versión final.
- **Impacto:** Evita que terceros puedan depurar la app y acceder a clases internas.
- **Estado:** Detectado en análisis estático, pendiente de corrección.



## Tips planificados según la escalabilidad del proyecto

### 4. Autenticación segura

- **Descripción:** Se implementará autenticación segura para futuras versiones que incluyan acceso personalizado.
- **Impacto:** Evita accesos no autorizados y protege datos sensibles del usuario.
- **Estado:** En etapa de diseño.

### 5. Protección contra inyección de código

- **Descripción:** Se validarán todas las entradas del usuario para evitar inyecciones SQL o XSS.
- **Impacto:** Previene corrupción de datos y ejecución de comandos maliciosos.
- **Estado:** Pendiente de implementación en formularios futuros.
