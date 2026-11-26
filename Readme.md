
# AutoWeb - Automatización de Pruebas Web

## 1. Descripción del proyecto

AutoWeb es un proyecto de automatización de pruebas web desarrollado para validar algunas de las funcionalidades principales de la página Automation Exercise.

El proyecto permite comprobar mediante pruebas automatizadas que las funcionalidades de navegación, inicio de sesión, registro de usuarios, búsqueda de productos y gestión del carrito funcionen correctamente.

## 2. Objetivo

Automatizar casos de prueba funcionales para verificar el comportamiento de las principales funcionalidades de la aplicación web.

## 3. Aplicación bajo prueba

- Nombre: Automation Exercise
- URL: https://www.automationexercise.com/
- Tipo de aplicación: Aplicación web de comercio electrónico.

## 4. Tecnologías utilizadas

- Java 17: lenguaje de programación.
- Maven: administración de dependencias y ejecución del proyecto.
- Selenium WebDriver: automatización del navegador.
- Serenity BDD: organización y generación de reportes de pruebas.
- Cucumber: definición de escenarios utilizando Gherkin.
- JUnit 4: ejecución y validación de pruebas.
- IntelliJ IDEA: entorno de desarrollo.

## 5. Estructura del proyecto

```text
AutoWeb/
├── src/
│   └── test/
│       ├── java/
│       │   └── org/example/
│       │       ├── runners/
│       │       └── stepdefinitions/
│       │
│       └── resources/
│           └── features/
│
├── target/
│   └── site/
│       └── serenity/
│
├── pom.xml
└── README.md
```

## 6. Casos de prueba automatizados

| Código | Descripción |
|--------|-------------|
| CP01 | Verificar la página principal |
| CP02 | Login con contraseña incorrecta |
| CP03 | Login con correo inexistente |
| CP04 | Registrar un usuario nuevo |
| CP07 | Buscar un producto existente |
| CP08 | Buscar un producto inexistente |
| CP09 | Agregar un producto al carrito |
| CP10 | Eliminar un producto del carrito |

## 7. Requisitos para ejecutar el proyecto

- Java JDK 17.
- Maven.
- IntelliJ IDEA.
- Navegador Google Chrome.
- Conexión a Internet.

## 8. Ejecución del proyecto

Desde la terminal, ubicarse en la carpeta principal del proyecto y ejecutar:

```bash
mvn clean verify
```

Este comando limpia los resultados anteriores, ejecuta las pruebas automatizadas y genera el reporte de Serenity.

## 9. Reporte de pruebas

El reporte generado por Serenity se encuentra en:

```text
target/site/serenity/index.html
```

Este reporte permite revisar los escenarios ejecutados y sus resultados.

## 10. Resultado esperado

Se espera que los 8 casos de prueba automatizados se ejecuten correctamente, sin fallos ni errores.
