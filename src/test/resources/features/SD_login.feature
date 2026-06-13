Feature: Login

  Scenario: Login exitoso

    Given el usuario abre la pagina de login
    When el usuario ingresa credenciales validas
    Then el usuario debe ver el inventario