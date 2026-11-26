
Feature: Gestión del carrito de compras

  Como cliente
  Quiero agregar productos al carrito
  Para verificar los artículos seleccionados

  Scenario: CP09 - Agregar un producto al carrito
    Given que el usuario está en la página principal
    When agrega el primer producto al carrito
    Then el producto debe aparecer en el carrito

  Scenario: CP10 - Eliminar un producto del carrito
    Given que el usuario tiene un producto en el carrito
    When elimina el producto seleccionado
    Then el carrito debe quedar vacío
