# 🥐 Sistema de Gestión de Panadería – DescuentosCafeteria

## 1. Descripción del proyecto

DescuentosCafeteria es una aplicación de escritorio desarrollada en Java, diseñada para gestionar pedidos y calcular automáticamente los descuentos aplicables a las compras realizadas en una panadería o cafetería.

El sistema permite procesar pedidos, calcular el valor total de los productos, validar las condiciones de descuento y mostrar un resumen de la compra.

## 2. Objetivo general

Desarrollar una aplicación que facilite la gestión de pedidos y el cálculo de descuentos mediante una interfaz gráfica, integrando programación orientada a objetos y una base de datos para el almacenamiento de información.

## 3. Tecnologías utilizadas

- **Java:** lenguaje de programación utilizado para desarrollar la aplicación.
- **Java Swing:** creación de la interfaz gráfica.
- **SQLite:** sistema de gestión de base de datos.
- **JDBC:** conexión entre Java y SQLite.
- **DBeaver:** administración y visualización de la base de datos.
- **IntelliJ IDEA:** entorno de desarrollo integrado.
- **Git y GitHub:** control de versiones y almacenamiento del proyecto.

## 4. Funcionalidades principales

- Registro y procesamiento de pedidos.
- Cálculo automático del valor total de la compra.
- Validación de las condiciones para aplicar descuentos.
- Aplicación del descuento del 15 % cuando el pedido supera los $10.000.
- Visualización del resumen de la compra.
- Organización de la información mediante una base de datos SQLite.

## 5. Estructura del proyecto

El proyecto se encuentra organizado mediante paquetes que permiten separar las responsabilidades del sistema:

- **modelo:** contiene las clases que representan los productos, pedidos y resultados.
- **vista:** contiene los elementos de la interfaz gráfica.
- **controlador:** gestiona la comunicación entre la vista y la lógica del sistema.
- **servicio:** contiene los procesos de cálculo y aplicación de descuentos.
- **persistencia:** permite gestionar la conexión y las operaciones relacionadas con la base de datos.

## 6. Base de datos

Se implementó una base de datos SQLite denominada `panaderia.db`, administrada mediante DBeaver.

La base de datos contiene las siguientes tablas:

- `productos`: almacena la información de los productos.
- `pedidos`: almacena los pedidos realizados.
- `detalle_pedido`: registra los productos asociados a cada pedido.

## 7. Herramientas de desarrollo

El desarrollo y las pruebas del aplicativo se realizaron utilizando IntelliJ IDEA y DBeaver, verificando el funcionamiento de las operaciones y la conexión con la base de datos mediante JDBC.

## 8. Control de versiones

El proyecto se publica en GitHub para facilitar el acceso al código fuente, su revisión, organización y mantenimiento.

## 9. Conclusión

El desarrollo de DescuentosCafeteria permitió integrar conocimientos de programación Java, interfaces gráficas, programación orientada a objetos, gestión de bases de datos y control de versiones.

El resultado es una aplicación organizada que permite gestionar pedidos y calcular descuentos, incorporando una estructura de almacenamiento mediante SQLite y una documentación que facilita su comprensión y mantenimiento.