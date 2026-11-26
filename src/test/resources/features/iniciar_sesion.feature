
Feature: Iniciar sesion de un usuario

  @IniciarSesion @HappyPath
  Scenario Outline: Iniciar sesion de manera exitosa con credenciales validas
    Given el usuario esta en la pagina de inicio
    And ingresa un nombre de usuario "<username>" y contrasenia "<password>"
    When selecciona el boton Login
    Then se realiza el inicio de sesion de manera exitosa

    Examples:
      | username      | password     |
      | standard_user | secret_sauce |

  @IniciarSesion @NegativePath
  Scenario Outline: Iniciar sesion con credenciales invalidas
    Given el usuario esta en la pagina de inicio
    And ingresa un nombre de usuario "<username>" y contrasenia "<password>"
    When selecciona el boton Login
    Then se muestra un mensaje de error

    Examples:
      | username      | password |
      | standard_user | pass123  |
