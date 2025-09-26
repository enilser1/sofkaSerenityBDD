# language: es
Característica: Sofka

  Antecedentes:
    Dado Un cliente ingresa a la pagina de demoblaze

  @EscenarioSofka
  Esquema del escenario: Sofka
    Cuando agrego al carrito <cantidad> producto(s)
    Y visualizo carrito con <cantidad> producto(s) para aceptar compra
    Y relleno el formulario de compra con <name>, <country>, <city>, <card>, <month> and <year>
    Entonces finalizo compra con exito

    Ejemplos:
      | cantidad | name | country | city | card | month | year |
      | 2      | Enilser | Peru | Lima | 466184 | Setiembre | 2025 |
