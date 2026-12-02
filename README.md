# Actividad_UT5 — Proyecto NetBeans y Componente Visual de Login MySQL (`actividad_ut5`)

## Estructura del Proyecto / Repositorio
* `Actividad_UT5/src/ut01_loginregister/`: Código fuente completo (`.java`) y vistas FXML/CSS del componente.
* `Actividad_UT5/lib/`: Dependencias incluidas (`mysql-connector-j-26.7.0.jar` y módulos del SDK de JavaFX).
* `Actividad_UT5/nbproject/`, `build.xml`, `manifest.mf`: Archivos de proyecto listos para abrir directamente en Apache NetBeans.
* `Actividad_UT5/dist/Actividad_UT5.jar`: Paquete distribuible (clases `.class` + código fuente `.java` + vistas `.fxml`/`.css`).
* `Actividad_UT5/docs/javadoc/`: Documentación técnica HTML generada con Javadoc (`Actividad_UT5/docs/javadoc/index.html`).
* `Actividad_UT5/examples/EjemploIntegracion.java`: Archivo de muestra para integrar el componente en otra aplicación JavaFX.
* `Actividad_UT5/test/LoginRegisterTest.java`: Código fuente de los tests unitarios con JUnit 4 (sin archivos `.class`).

---

## 1. Descripción General
* **Qué es:** Componente visual reutilizable desarrollado en JavaFX que proporciona una interfaz de inicio de sesión y un panel de configuración de conexión a servidor MySQL.
* **Para qué sirve:** Autentica usuarios contra una base de datos MySQL local o remota (persistiendo los parámetros mediante `java.util.prefs.Preferences` sin modificar el código fuente) y notifica a la aplicación anfitriona si el usuario resulta validado a través de la interfaz pública `LoginListener`.
* **A quién va dirigido:** Desarrolladores de aplicaciones de escritorio en Java/JavaFX que requieran integrar un módulo de control de acceso configurable y desacoplado.

---

## 2. Dependencias y Entorno
* **IDE / Compilación:** Apache NetBeans (proyecto Java Ant) con **JDK 17 o superior**.
* **JavaFX SDK (`Actividad_UT5/lib/`):** Módulos `javafx.base`, `javafx.controls`, `javafx.fxml`, `javafx.graphics`.
* **Driver JDBC (`Actividad_UT5/lib/`):** `mysql-connector-j-26.7.0.jar`.
* **Paquetes estándar:** `java.sql` y `java.util.prefs`.

---

## 3. Instrucciones de Uso e Integración
1. **Abrir en NetBeans:** Descomprime el proyecto y ábrelo en NetBeans (`File > Open Project > Actividad_UT5`). Todas las librerías de `lib/` y argumentos `--module-path` ya están configurados.
2. **Integración en otra aplicación:** Añade `dist/Actividad_UT5.jar`, `mysql-connector-j-26.7.0.jar` y JavaFX al proyecto destino e invoca `actividad_ut5.Main.mostrarLogin(stage, listener)`.
3. **Configuración externa:** Pulsa **"Configurar base de datos"** en la ventana de login para configurar usuario, contraseña, base de datos, tabla y columnas MySQL sin tocar el código fuente.

Ejemplo completo en [`Actividad_UT5/examples/EjemploIntegracion.java`](Actividad_UT5/examples/EjemploIntegracion.java).

---

## 4. Documentación Técnica (Javadoc)
Disponible en [`Actividad_UT5/docs/javadoc/index.html`](Actividad_UT5/docs/javadoc/index.html) (también regenerable en NetBeans con *Run > Generate Javadoc*).

---

## 5. Tests Unitarios
Código fuente en [`Actividad_UT5/test/LoginRegisterTest.java`](Actividad_UT5/test/LoginRegisterTest.java) (únicamente `.java`, sin `.class`).
* **Dependencia utilizada:** **JUnit 4** (`junit-4.10.jar` / `org.junit.runner.JUnitCore`).
