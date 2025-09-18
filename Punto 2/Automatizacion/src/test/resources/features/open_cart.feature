#Autor: Liseth Combita
#language: es

@Regresion
Característica: Flujo completo de E-commerce en OpenCart
  Como cliente de la tienda online
  Quiero navegar por la tienda, gestionar mi cuenta y realizar una compra
  Para adquirir los artículos de manera exitosa y probar el sistema integralmente

  Antecedentes:
    Dado que abro la url de la pagina OpenCart

  @CP01
  Esquema del escenario: Registro de un nuevo usuario
    Cuando me registro con datos válidos
      | nombre   | apellido   | correo   | telefono   | clave   | confirmarClave   |
      | <nombre> | <apellido> | <correo> | <telefono> | <clave> | <confirmarClave> |
    Entonces debo ver un mensaje de confirmación de registro

    Ejemplos:
      | nombre | apellido | correo                     | telefono    | clave     | confirmarClave |
      | Liseth | Combita  | liseth_pruebas@yopmail.com | 38928378723 | 123456789 | 123456789      |


  @CP02
  Esquema del escenario: Inicio de Sesión Exitoso
    Y abro el menu de My account y selecciono Login
    Cuando ingreso las credenciales
      | correo   | clave   |
      | <correo> | <clave> |
    Entonces valido que inicio sesion correctamente

    Ejemplos:
      | correo                     | clave     |
      | liseth_pruebas@yopmail.com  | 123456789 |


  @CP03
  Esquema del escenario: Inicio de Sesión Fallido
    Y abro el menu de My account y selecciono Login
    Cuando ingreso las credenciales invalidas
      | correo   | clave   |
      | <correo> | <clave> |
    Entonces debería ver un mensaje de error indicando credenciales incorrectas

    Ejemplos:
      | correo                     | clave      |
      | liseth_pruebas@yopmail.com | 1234567891 |


  @CP04
  Esquema del escenario: Flujo de Compra y Carrito de Compras
    Y abro el menu de My account y selecciono Login
    Cuando ingreso las credenciales
      | correo   | clave   |
      | <correo> | <clave> |
    Entonces valido que inicio sesion correctamente
    Y ingreso al menu de Laptops y Notebooks
    Y selecciono y agrego el producto MacBook Pro
    Entonces valido que el producto se agrego al carrito exitosamente
    Y realizo la busqueda del segundo producto
      | producto   |
      | <producto> |
    Y selecciono y agrego al carrito el producto Samsung Galaxy
    Y ingreso al carrito y elimino el producto MacBook Pro
    Y aumento la cantidad de productos de la Samsung Galaxy Tab
    Y completo el proceso de compra
    Entonces valido que se realizo la compra exitosamente

    Ejemplos:
      | correo                     | clave     | producto       |
      | liseth_pruebas@yopmail.com | 123456789 | Samsung Galaxy |

