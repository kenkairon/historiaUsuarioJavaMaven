@ficha
Feature: Carga de ficha clínica
  Como médico
  Quiero registrar la ficha clínica de un paciente
  Para tener su historial en el sistema

  Scenario: Ingresar datos de ficha clínica
    Given que estoy logueado como médico
    When ingreso los siguientes datos de la ficha
      | campo       | valor               |
      | nombre      | Juan Pérez           |
      | diagnostico | Gripe                |
      | edad        | 30                   |
      | tratamiento | Paracetamol 500mg    |
    Then debería visualizar el mensaje "Ficha registrada con éxito."