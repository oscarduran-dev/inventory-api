INVENTORY API

ENGLISH

PROJECT OVERVIEW
Inventory API is a REST API developed with Java and Spring Boot. Its purpose is to manage products and perform basic inventory operations.


TECHNOLOGIES
- Java 21
- Spring Boot 4.2.0
- Maven
- Spring Web MVC

CURRENT FEATURES
- Retrieve all products.
- Retrieve a product by ID.
- Search products by name.
- Create new products.
- Update existing products.
- Delete products.

API ENDPOINTS
GET /products
Get all products.

GET /products/{id}
Get a product by ID.

GET /products/search?name={name}
Search products by name.

POST /products
Create a product.

PUT /products/{id}
Update a product.

DELETE /products/{id}
Delete a product.

GETTING STARTED

1. Clone the repository.
2. Make sure Java 21 is installed.
3. Open the project in your preferred IDE.
4. Run the application.

The API will be available at:
http://localhost:8080

PROJECT STATUS

This project is currently under development. Product data is stored in memory and will be replaced with database persistence in future updates.


ESPAÑOL

DESCRIPCIÓN DEL PROYECTO
Inventory API es una API REST desarrollada con Java y Spring Boot. Su objetivo es gestionar productos y realizar operaciones básicas de inventario.


TECNOLOGÍAS
- Java 21
- Spring Boot 4.2.0
- Maven
- Spring Web MVC

FUNCIONALIDADES ACTUALES
- Consultar todos los productos.
- Consultar un producto por ID.
- Buscar productos por nombre.
- Crear nuevos productos.
- Actualizar productos existentes.
- Eliminar productos.

ENDPOINTS DE LA API

GET /products
Obtener todos los productos.

GET /products/{id}
Obtener un producto por ID.

GET /products/search?name={name}
Buscar productos por nombre.

POST /products
Crear un producto.

PUT /products/{id}
Actualizar un producto.

DELETE /products/{id}
Eliminar un producto.

CÓMO EJECUTAR EL PROYECTO
1. Clonar el repositorio.
2. Verificar que Java 21 esté instalado.
3. Abrir el proyecto en el IDE de preferencia.
4. Ejecutar la aplicación.

La API estará disponible en:
http://localhost:8080

ESTADO DEL PROYECTO

El proyecto se encuentra actualmente en desarrollo. Los productos se almacenan en memoria y en futuras actualizaciones se implementará la persistencia mediante una base de datos.