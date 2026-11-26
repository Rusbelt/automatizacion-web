
# Trabajo 2 de Automatización de Pruebas WEB

## Descripción

El proyecto consiste en automatizar pruebas funcionales de la página web SauceDemo, validando el inicio de sesión, el carrito de compras y el proceso de compra mediante escenarios positivos y negativos.

Página web: https://www.saucedemo.com/

## Tecnologías utilizadas

- Java 17
- Maven
- Selenium WebDriver
- Serenity BDD
- Cucumber
- Gherkin
- Patrón Screenplay
- IntelliJ IDEA

## Escenarios automatizados

| N° | Escenario | Tipo |
|---|---|---|
| 1 | Inicio de sesión con credenciales válidas | Positivo |
| 2 | Inicio de sesión con credenciales inválidas | Negativo |
| 3 | Agregar un producto al carrito | Positivo |
| 4 | Realizar una compra de manera exitosa | Positivo |
| 5 | Eliminar un producto del carrito | Positivo |
| 6 | Realizar una compra con datos incompletos | Negativo |

Total: 6 escenarios, 4 positivos y 2 negativos.

## Estructura del proyecto

- Pages: Localizadores de los elementos de la página.
- Tasks: Acciones realizadas por el usuario.
- Questions: Validación de los resultados.
- Utils: Métodos de apoyo y capturas de pantalla.
- StepDefinition: Implementación de los escenarios.
- Features: Escenarios escritos en Gherkin.
- RunnerTest: Ejecución de las pruebas.

## Ejecución del proyecto

1. Abrir el proyecto en IntelliJ IDEA.
2. Cargar las dependencias de Maven.
3. Abrir la clase RunnerTest.java.
4. Ejecutar Run 'RunnerTest'.

## Generación del reporte Serenity

Después de ejecutar las pruebas, ingresar el siguiente comando en la terminal:

    mvn serenity:aggregate
## Evidencias

Durante la ejecución se generan capturas de pantalla que permiten visualizar las acciones realizadas y los resultados obtenidos en cada escenario.

Las capturas personalizadas se almacenan en la carpeta evidencias.

El reporte de Serenity permite visualizar el resultado de las pruebas automatizadas y sus respectivas evidencias.
