# Vulnerabilities Report

## Summary

- Total vulnerabilities found: 5
- Critical: 0
- High: 2
- Medium: 3
- Low: 0

## Detailed Findings

## 1. App firmada con certificado de depuración
- **Description:** La aplicación está firmada con un certificado de depuración (CN=Android Debug). Esto no es seguro para entornos de produccion.
- **Severity:** High
- **Impact:** Permite que cualquier app con el mismo certificado interactúe con componentes protegidos por permisos de firma.
- **Steps to Reproduce:** Revisar la sección de certificados en MobSF.
- **Remediation:** Firmar la app con un certificado válido en modo release antes de distribuirla.

## 2. Depuración habilitada (android:debuggable=true)
- **Description:** El manifiesto contiene android:debuggable=true, lo que permite que la app sea depurada incluso en producción.
- **Severity:** High
- **Impact:** Facilita el análisis inverso, acceso a clases internas y extracción de datos sensibles.
- **Steps to Reproduce:** Revisar el AndroidManifest.xml o la sección de análisis de manifiesto en MobSF.
- **Remediation:** Establecer android:debuggable=false en la versión final de la app.

## 3. Copias de seguridad habilitadas (android:allowBackup=true)
- **Description:** El manifiesto permite realizar copias de seguridad de los datos de la aplicación mediante ADB.
- **Severity:** Medium
- **Impact:** Usuarios con depuración USB habilitada pueden extraer datos sensibles fuera del dispositivo.
- **Steps to Reproduce:** Revisar el AndroidManifest.xml o la sección de análisis de manifiesto en MobSF.
- **Remediation:** Establecer android:allowBackup="false" para evitar la extracción no autorizada de datos.

## 4. Receptor exportado con permiso inseguro (android:exported=true)
- **Description:** Se detectó un receptor de difusión (ProfileInstallReceiver) compartido con otras apps, protegido por un permiso (android.permission.DUMP) no definido en la app.
- **Severity:** Medium
- **Impact:** Si el permiso es de tipo normal o peligroso, otras apps maliciosas podrían interactuar con el receptor.
- **Steps to Reproduce:** Revisar la sección de componentes exportados en MobSF.
- **Remediation:** Verificar el nivel de protección del permiso y restringir el acceso mediante permisos de firma o eliminando la exportación si no es necesaria.

## 5. Compatibilidad con versiones vulnerables de Android
- **Description:** La app puede instalarse en versiones antiguas de Android (minSdk=26), incluyendo Android 8.0, que contiene múltiples vulnerabilidades conocidas.
- **Severity:** Medium
- **Impact:** Los usuarios que instalen la app en dispositivos antiguos podrían estar expuestos a riesgos no mitigados por actualizaciones de seguridad.
- **Steps to Reproduce:** Revisar la sección de compatibilidad en MobSF.
- **Remediation:** Establecer minSdkVersion en 29 o superior para garantizar actualizaciones de seguridad razonables.