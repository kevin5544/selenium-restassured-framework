#language es
  @ui @regression
  # language: es
@ui @regression
Característica: Inicio de sesión en Sauce Demo
  Como cliente de la tienda
  Quiero iniciar sesión
  Para poder comprar productos

  Antecedentes:
    Dado que estoy en la página de login

  @smoke
  Escenario: Login exitoso con el usuario estándar
    Cuando inicio sesión con el usuario "standard_user"
    Entonces veo la página de productos

  Esquema del escenario: Login fallido con credenciales inválidas
    Cuando inicio sesión con el usuario "<usuario>" y la contraseña "<password>"
    Entonces veo el mensaje de error "<mensaje>"

    Ejemplos:
      | usuario         | password      | mensaje                               |
      | locked_out_user | secret_sauce  | Sorry, this user has been locked out. |
      | standard_user   | password_mala | Username and password do not match    |
      |                 | secret_sauce  | Username is required                  |