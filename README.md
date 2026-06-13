# FRAMEWORK DE AUTOMATIZACIÓN SELENIUM + CUCUMBER

# Descripción

Framework de automatización de pruebas desarrollado con Java, Selenium WebDriver, Cucumber BDD, JUnit 5, Gradle y Extent Reports.

Este proyecto implementa buenas prácticas de automatización UI utilizando el patrón Page Object Model (POM), captura automática de evidencias, reportes detallados y una arquitectura escalable para pruebas funcionales.

# Tecnologías Utilizadas

* Java 21
* Selenium WebDriver 4
* Cucumber 7
* JUnit 5
* Gradle
* Extent Reports
* WebDriverManager

# Características Principales

## Automatización de Pruebas

* Automatización de pruebas web con Selenium WebDriver.
* Implementación de Behavior Driven Development (BDD) mediante Cucumber.
* Integración con JUnit 5.
* Uso del patrón Page Object Model (POM).
* Soporte para Data Tables de Cucumber.
* Código reutilizable y fácil de mantener.

## Reportes y Evidencias

* Generación automática de reportes con Extent Reports.
* Captura de pantalla en cada paso ejecutado.
* Captura automática de pantalla cuando un escenario falla.
* Identificación del paso exacto donde ocurre el error.
* Visualización del mensaje de error dentro del reporte.
* Evidencias organizadas para facilitar el análisis de resultados.

## Utilidades del Framework

* Gestión automática de drivers mediante WebDriverManager.
* Inicialización centralizada del navegador.
* Hooks para configuración y limpieza de escenarios.
* Seguimiento de pasos ejecutados.
* Gestión de errores para mejorar la trazabilidad de fallos.

# Estructura del Proyecto

```text
src
├── test
│   ├── java
│   │   ├── saucedemo
│   │   │   ├── pages
│   │   │   ├── steps
│   │   │   └── runners
│   │   │
│   │   └── utils
│   │       ├── DriverManager
│   │       ├── Hooks
│   │       ├── StepTracker
│   │       ├── ErrorTracker
│   │       ├── StepListener
│   │       ├── ExtentManager
│   │       └── ExtentTestManager
│   │
│   └── resources
│       └── features
│
├── build.gradle
└── README.md
```

# Patrón de Diseño

El framework utiliza el patrón Page Object Model (POM).

Beneficios:

* Mayor mantenibilidad.
* Menor duplicación de código.
* Separación clara entre lógica de negocio y automatización.
* Escalabilidad para nuevos casos de prueba.
* Mejor legibilidad del código.

# Ejecución de Pruebas

Ejecutar todas las pruebas:

gradlew test

Ejecutar escenarios por etiqueta:

@ConfigurationParameter(
key = FILTER_TAGS_PROPERTY_NAME,
value = "@Test01"
)

Luego ejecutar:

gradlew test

# Estrategia de Captura de Evidencias

## Captura por Paso

El framework genera automáticamente una captura de pantalla después de cada paso ejecutado y la adjunta al reporte.

## Captura por Error

Cuando un escenario falla:

* Se genera una captura final.
* Se identifica el paso que produjo el error.
* Se registra el mensaje de error.
* Se adjunta la evidencia correspondiente al reporte.

Ejemplo:

❌ Escenario Fallido

Paso:
Then el usuario realiza el checkout

Error:
expected: <A> but was: <B>

# Reportes

Al finalizar la ejecución se genera automáticamente un reporte HTML utilizando Extent Reports.

Ubicación:

build/reports/ExtentReport.html

El reporte incluye:

* Resumen de ejecución.
* Escenarios exitosos.
* Escenarios fallidos.
* Evidencia por cada paso.
* Capturas de pantalla.
* Mensajes de error.
* Tiempos de ejecución.

# Ejemplo de Escenario

Feature: Flujo de Compra

Scenario: Realizar Compra

Given el usuario abre la página de login
When el usuario ingresa credenciales válidas
Then el usuario visualiza el inventario
And el usuario agrega productos al carrito
And el usuario completa el checkout

# Comandos Gradle

Limpiar proyecto:

gradlew clean

Ejecutar pruebas:

gradlew test

Compilar proyecto:

gradlew build

# Capacidades Actuales

* Automatización Web con Selenium.
* Pruebas BDD con Cucumber.
* Ejecución con JUnit 5.
* Reportes Extent Reports.
* Evidencia por paso.
* Captura automática de errores.
* Seguimiento de pasos ejecutados.
* Implementación Page Object Model.
* Gestión automática de drivers.
* Arquitectura escalable para nuevos escenarios.

# Mejoras Futuras

Posibles extensiones del framework:

* Ejecución paralela.
* Pruebas Cross Browser.
* Integración con Jenkins o GitHub Actions.
* Ejecución mediante Docker.
* Integración con Selenium Grid.
* Automatización de APIs con REST Assured.
* Validación de Base de Datos.
* Gestión avanzada de datos de prueba.
* Configuración por ambientes (QA, UAT, Producción).

# Autor

Matías Solís

QA Automation Engineer

Tecnologías:

* Selenium WebDriver
* Java
* Cucumber
* JUnit 5
* REST Assured
* SQL
* Automatización de Pruebas

# Licencia

Proyecto desarrollado con fines educativos, demostración de conocimientos y construcción de portafolio profesional de automatización de pruebas.
