
Feature: Acceso a la tienda virtual

  Como usuario
  Quiero ingresar a la tienda virtual
  Para comprobar que funciona correctamente

  Scenario: CP01 - Ingresar a la página principal
    Given que el usuario abre el navegador
    When ingresa a la tienda virtual
    Then debe visualizar la página principal correctamente
