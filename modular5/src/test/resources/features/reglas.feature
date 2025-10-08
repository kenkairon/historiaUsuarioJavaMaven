@reglas
Feature: Validación de reglas clínicas

  Scenario Outline: Validar reglas clínicas de edad y tratamiento
    Given que estoy logueado como médico
    When ingresa el nombre juan y ingreso la edad "<edad>" y ingreso el diagnóstico "<diagnostico>" y ingreso el tratamiento "<tratamiento>"
    Then el sistema muesta el mensaje "<mensaje>"

    Examples:
    | edad | diagnostico   | tratamiento  | mensaje                                                           |
    | 10   | Pediátrico    | Completado   | Ficha registrada con éxito.                                       |
    | 10   | Adulto        | Completado   | Para menores de 12 años, el diagnóstico debe ser \"Pediátrico\".  |
    | 15   | Adulto        | Completado   | Ficha registrada con éxito.                                       |
    | 15   | Adulto        |              | El tratamiento es obligatorio para guardar la ficha.              |
    | 8    | Pediátrico    |              | El tratamiento es obligatorio para guardar la ficha.              |
