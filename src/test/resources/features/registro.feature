
Feature: Registro de usuarios

  Como visitante
  Quiero crear una cuenta
  Para acceder a las funcionalidades de la tienda

  Scenario: CP04 - Registrar un usuario nuevo
    Given que el usuario ingresa a la opción de registro
    When completa los datos iniciales de registro
    And completa la información de su cuenta
    Then la cuenta debe crearse correctamente
    And debe aparecer el usuario autenticado
