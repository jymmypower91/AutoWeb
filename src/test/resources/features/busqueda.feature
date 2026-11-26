
Feature: Buscar productos

  Como cliente
  Quiero buscar productos
  Para encontrar artículos de mi interés

  Scenario: CP07 - Buscar un producto existente
    Given que el usuario está en la página principal
    When busca el producto "Blue Top"
    Then debe visualizar los productos encontrados

  Scenario: CP08 - Buscar un producto inexistente
    Given que el usuario está en la página principal
    When busca el producto "ProductoInexistenteAutoWeb"
    Then no debe visualizar productos relacionados
