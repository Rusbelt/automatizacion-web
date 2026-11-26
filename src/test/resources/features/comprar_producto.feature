
Feature: Compra de productos

  Background:
    Given el usuario esta en la pagina de inicio
    And ingresa un nombre de usuario "standard_user" y contrasenia "secret_sauce"
    And selecciona el boton Login

  @ComprarProducto @HappyPath
  Scenario Outline: Agregar un producto al carrito de manera exitosa
    When selecciona un producto
    And ingresa al carrito de compras
    Then se visualiza el producto "<producto>" en el carrito

    Examples:
      | producto           |
      | Sauce Labs Backpack |

  @ComprarProducto @HappyPath
  Scenario Outline: Realizar una compra de manera exitosa
    When selecciona un producto
    And ingresa al carrito de compras
    And selecciona el boton Checkout
    And ingresa el nombre "<nombre>" apellido "<apellido>" y codigo postal "<codigo>"
    And finaliza la compra
    Then se muestra el mensaje de confirmacion "<mensaje>"

    Examples:
      | nombre | apellido | codigo | mensaje                   |
      | Mario  | Castilla | 13001  | Thank you for your order! |

  @ComprarProducto @HappyPath
  Scenario Outline: Eliminar un producto del carrito de manera exitosa
    When selecciona un producto
    And ingresa al carrito de compras
    And elimina el producto del carrito
    Then el carrito contiene <cantidad> productos

    Examples:
      | cantidad |
      | 0        |

  @ComprarProducto @NegativePath
  Scenario Outline: Realizar una compra con datos incompletos
    When selecciona un producto
    And ingresa al carrito de compras
    And selecciona el boton Checkout
    And ingresa solamente el apellido "<apellido>" y codigo postal "<codigo>"
    And selecciona el boton Continue
    Then se muestra el mensaje de error de compra "<mensaje>"

    Examples:
      | apellido | codigo | mensaje                       |
      | Castilla | 13001  | Error: First Name is required |
