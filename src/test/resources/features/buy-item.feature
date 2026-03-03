
Feature: Compra de productos en SwagLabs

Scenario: Compra exitosa de un producto
  Given el usuario inicia sesion en SwagLabs
  When agrega un producto al carrito
  And realiza el checkout
  Then la compra debe ser exitosa




