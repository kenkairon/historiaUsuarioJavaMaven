@login
Feature: Inicio de sesión de médico
  Scenario: Validar inicio de sesión valido
    Given que estoy en la página de login
    When ingreso el usuario "doctor" y la contraseña "password"
    Then debería acceder a la página de ficha clínica

  Scenario: Validar inicio de sesión con credenciales invalidas
    Given que estoy en la página de login
    When ingreso el usuario "incorrecto" y la contraseña "Incorrecta"
    Then debería ver el mensaje "Credenciales inválidas. Intenta de nuevo."

