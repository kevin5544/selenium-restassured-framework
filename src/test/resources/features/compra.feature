# language: es
@ui @regression
Característica: Compra de productos
  Como cliente de la tienda
  Quiero comprar productos
  Para recibirlos en mi casa

  @smoke
  Escenario: Comprar dos productos de punta a punta
    Dado que inicié sesión como "standard_user"
    Cuando agrego al carrito los productos:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
    Entonces el contador del carrito muestra 2
    Cuando voy al carrito
    Entonces veo los productos que agregué
    Cuando completo mis datos con nombre "Kevin", apellido "Alatorre" y código postal "54960"
    Entonces el total es "Total: $43.18"
    Cuando finalizo la compra
    Entonces veo el mensaje "Thank you for your order!"