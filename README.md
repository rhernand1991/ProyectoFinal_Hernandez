
# Proyecto Final - Test Automation

## Autora
Rocío Hernández

## Descripción del proyecto

Proyecto integrador del curso de QA Automation de Ícaro.

El objetivo es automatizar un flujo funcional de OrangeHRM, aplicando los conceptos de Programación Orientada a Objetos, Selenium WebDriver, Page Object Model, Gherkin, Cucumber y TestNG.

## Tecnologías utilizadas

- Java 25
- Maven
- Selenium WebDriver 4.10.0
- Cucumber Java 7.13.0
- Cucumber TestNG 7.13.0
- TestNG 7.8.0
- IntelliJ IDEA
- Git y GitHub

## Escenarios automatizados

1. Login exitoso.
2. Búsqueda de un empleado en la sección PIM.
3. Flujo completo E2E: inicio de sesión, búsqueda de empleado y cierre de sesión.

## Sitio utilizado

https://opensource-demo.orangehrmlive.com/

## Patrón de diseño

Se utiliza Page Object Model (POM), aplicando herencia y encapsulamiento para separar las acciones de las páginas de la lógica de las pruebas.

## Ejecución del proyecto

1. Clonar el repositorio.
2. Abrir el proyecto en IntelliJ IDEA.
3. Configurar Java 25.
4. Cargar las dependencias de Maven.
5. Verificar la compatibilidad entre Google Chrome y ChromeDriver.
6. En caso de ser necesario, configurar ChromeDriver en las opciones de ejecución de IntelliJ mediante la propiedad:
   -Dwebdriver.chrome.driver="RUTA_AL_CHROMEDRIVER"
7. Ejecutar el archivo testng.xml.

## Resultados

En la última ejecución se obtuvieron los siguientes resultados:

- Escenarios ejecutados: 3.
- Escenarios exitosos: 3.
- Escenarios fallidos: 0.
