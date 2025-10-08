# Validación de Historias de Usuario Clínicas con Cucumber y BDD

## Módulo 5 - Sesión 5 - Actividad Modular

- Objetivo: 
    Evaluar la capacidad del estudiante para diseñar, estructurar y desarrollar un proyecto de automatización de pruebas funcionales utilizando Java, Cucumber, Selenium WebDriver y Maven. El estudiante deberá aplicar el enfoque BDD mediante la redacción de historias de usuario en lenguaje Gherkin, integrando múltiples escenarios, datos parametrizados, Tags y Hooks. Asimismo, se espera la aplicación de buenas prácticas de automatización como el uso del patrón Page Object Model y WebDriverManager, junto con la generación de reportes y documentación clara.

- Contexto:
    En este proyecto final, pondrás en práctica todos los conceptos aprendidos sobre BDD con Java y Cucumber, simulando el proceso de automatización de historias de usuario en un sistema de gestión clínica. Crearás pruebas a nivel funcional para validar flujos críticos como login de médicos, carga de fichas clínicas, y validación de reglas de negocio.

- Formato de entrega: 
    Archivo comprimido .zip o .rar con código fuente y PDF

## Requerimientos:

Un proyecto Maven funcional que contenga:
- Archivos .feature bien redactados usando Gherkin.
- Steps implementados con Java y Selenium WebDriver.
- Uso correcto de Tags para filtrar pruebas.
- Hooks para inicialización, cierre y manejo de errores.
- Escenarios con datos parametrizados y tablas.
- Reporte en formato JSON o HTML.
- Documentación breve de cómo ejecutar las pruebas.

## Requisitos funcionales

### Historia de usuario 1 – inicio de sesión de médico
- Validar login con credenciales válidas.
- Validar mensaje de error con credenciales inválidas.

### Historia de usuario 2 – Carga de ficha clínica
- Ingresar nombre, diagnostico, edad y tratamiento.
- Mostrar mensajes de confirmación.

### Historia de usuario 3 – Validación de reglas clínicas
- Si la edad es menor de 12, diagnostico debe ser “Pediátrico”.
- Si no se completa el tratamiento, no se puede guardar.


### Actividades Clave a Desarrollar
| Actividad | Tipo |
|-----------------------------------------------|----------------|
| Redacción de Features con Gherkin             | Especificación |
| Implementación de Steps con Java + Selenium   | Técnica        |
| Uso de Tags (@login, @ficha, @reglas)         | Organización   |
| Uso de Scenario Outline y DataTable           | Datos          |
| Implementación de Hooks para iniciar navegador y screenshots | Control flujo |
| Generación de reporte de ejecución con Cucumber plugin | Evidencia      |



## Equipo 4: 
- Eduardo Arellano
- Fabiola Díaz
- Felipe Lobos
- Carlos Vasquez

## Datos de trabajo:

https://clinica-modular.netlify.app/

- user: doctor 
- password: 'password'

## Comandos:

```bash
mvn clean test
```

