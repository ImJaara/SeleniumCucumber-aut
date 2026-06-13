Feature: Login

  @Test01
  Scenario: Realizar Compra

    Given el usuario abre la pagina de login
    When el usuario ingresa credenciales validas
    And el usuario debe ver el inventario
    And el usuario obtiene los nombres de los productos en la pagina
    And se listan 6 productos en total
    And el usuario agrega al carrito los productos
      | producto              |
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
    And el usuario va al carrito y verifica los 2 productos agregados
    Then el usuario realiza el checkout