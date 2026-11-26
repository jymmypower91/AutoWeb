
Feature: Inicio de sesión en la tienda virtual

  Como usuario registrado
  Quiero iniciar sesión
  Para acceder a mi cuenta

  Scenario: CP02 - Iniciar sesión con contraseña incorrecta
    Given que el usuario está en la página de inicio de sesión
    When ingresa el correo "jymmypower@hotmail.com"
    And ingresa la contraseña "falso123"
    And presiona el botón de inicio de sesión
    Then debe visualizar el mensaje de credenciales incorrectas

  Scenario: CP03 - Iniciar sesión con correo inexistente
    Given que el usuario está en la página de inicio de sesión
    When ingresa el correo "correo_inexistente_autoweb@example.com"
    And ingresa la contraseña "Password123"
    And presiona el botón de inicio de sesión
    Then debe visualizar el mensaje de credenciales incorrectas
