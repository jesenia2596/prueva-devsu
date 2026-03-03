
Feature: Compra de multiples productos en SwagLabs

Scenario: Compra de multiples productos
  Given el usuario inicia sesion en SwagLabs
  When agrega entre 3 y 5 productos al carrito
  And realiza el checkout
  Then la compra debe ser exitosa


