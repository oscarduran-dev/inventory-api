INVENTORY API
ENGLISH

PROJECT OVERVIEW
Inventory API is a REST API developed with Java and Spring Boot. Its purpose is to manage products and perform basic inventory operations.
The application follows a layered architecture to separate HTTP handling, business logic, and data access.

TECHNOLOGIES
- Java 21
- Spring Boot 4.2.0
- Maven
- Spring Web MVC
- Spring Boot Starter Validation


CURRENT FEATURES
- Retrieve all products.
- Retrieve a product by ID.
- Search products by name (case-insensitive).
- Create new products.
- Update existing products.
- Delete products.
- Validate incoming request data using Bean Validation.
- Handle exceptions globally using @RestControllerAdvice.
- Return structured error responses.
- Use DTOs to separate request and response data.
- Use constructor-based dependency injection.


ARCHITECTURE
The application follows a Controller-Service-Repository architecture:
- Controller: Handles HTTP requests and responses.
- Service: Contains business logic, coordinates operations, and maps between DTOs and Product objects.
- Repository: Handles in-memory product storage, retrieval, searching, and deletion.

Additional components:
- DTOs: Separate incoming request data from outgoing response data.
- GlobalExceptionHandler: Centralizes exception handling and provides consistent error responses.
- ProductNotFoundException: Custom exception for products that do not exist.


API ENDPOINTS
| Method | Endpoint                     | Description              | HTTP Responses                         |
|--------|------------------------------|--------------------------|----------------------------------------|
|   GET  | /products                    | Get all products.        | 200 OK                                 |
|   GET  | /products/{id}               | Get a product by ID.     | 200 OK, 404 Not Found                  |
|   GET  | /products/search?name={name} | Search products by name. | 200 OK                                 |
|   POST | /products                    | Create a product.        | 201 Created, 400 Bad Request           |
|   PUT  | /products/{id}               | Update a product. 	   | 200 OK, 400 Bad Request, 404 Not Found |
|  DELETE| /products/{id}               | Delete a product. 	   | 204 No Content, 404 Not Found          |


VALIDATION AND ERROR HANDLING
- Request data is validated using Jakarta Bean Validation annotations.
- Invalid request data returns HTTP 400 Bad Request.
- Missing products return HTTP 404 Not Found.
- Exceptions are handled centrally through GlobalExceptionHandler.
- Error responses include status, error description, and message.


GETTING STARTED
1. Clone the repository.
2. Make sure Java 21 is installed.
3. Open the project in your preferred IDE.
4. Run the application.

The API will be available at: http://localhost:8080


PROJECT STATUS
This project is currently under development. Product data is stored in memory, so all changes are temporary and are lost when the application restarts.
Database persistence using Spring Data JPA and MySQL will be implemented in future updates.

------------------------------------------------------------------------------------------------------------------------------------------------

ESPAÑOL

DESCRIPCIÓN DEL PROYECTO
Inventory API es una API REST desarrollada con Java y Spring Boot. Su objetivo es gestionar productos y realizar operaciones básicas de inventario.
La aplicación utiliza una arquitectura por capas para separar el manejo de solicitudes HTTP, la lógica de negocio y el acceso a los datos.


TECNOLOGÍAS
- Java 21
- Spring Boot 4.2.0
- Maven
- Spring Web MVC
- Spring Boot Starter Validation


FUNCIONALIDADES ACTUALES
- Consultar todos los productos.
- Consultar un producto por ID.
- Buscar productos por nombre (sin distinguir mayúsculas y minúsculas).
- Crear nuevos productos.
- Actualizar productos existentes.
- Eliminar productos.
- Validar los datos recibidos mediante Bean Validation.
- Manejar excepciones de forma global mediante @RestControllerAdvice.
- Devolver respuestas de error estructuradas.
- Utilizar DTOs para separar los datos de entrada y salida.
- Implementar inyección de dependencias mediante constructores.


ARQUITECTURA
La aplicación sigue una arquitectura Controller-Service-Repository:

- Controller: Recibe las solicitudes HTTP y devuelve las respuestas.
- Service: Contiene la lógica de negocio, coordina las operaciones y realiza la conversión entre DTOs y objetos Product.
- Repository: Se encarga del almacenamiento en memoria, consulta, búsqueda y eliminación de productos.

Componentes adicionales:

- DTOs: Separan los datos recibidos en las solicitudes de los datos enviados en las respuestas.
- GlobalExceptionHandler: Centraliza el manejo de excepciones y proporciona respuestas de error consistentes.
- ProductNotFoundException: Excepción personalizada para productos que no existen.


ENDPOINTS DE LA API

| Método | Endpoint 					| Descripción                  | Respuestas HTTP                       |
|--------|------------------------------|------------------------------|---------------------------------------|
| GET    | /products 					| Obtener todos los productos. | 200 OK                                |
| GET    | /products/{id}               | Obtener un producto por ID.  | 200 OK, 404 Not Found                 |
| GET    | /products/search?name={name} | Buscar productos por nombre. | 200 OK                                |
| POST   | /products 					| Crear un producto. 		   | 201 Created, 400 Bad Request          |
| PUT    | /products/{id} 				| Actualizar un producto. 	   | 200 OK, 400 Bad Request, 404 Not Found|
| DELETE | /products/{id} 				| Eliminar un producto.        | 204 No Content, 404 Not Found         |


VALIDACIONES Y MANEJO DE ERRORES
- Los datos recibidos se validan mediante anotaciones de Jakarta Bean Validation.
- Los datos inválidos generan una respuesta HTTP 400 Bad Request.
- Los productos inexistentes generan una respuesta HTTP 404 Not Found.
- Las excepciones se manejan de forma centralizada mediante GlobalExceptionHandler.
- Las respuestas de error incluyen el código de estado, la descripción del error y el mensaje correspondiente.


CÓMO EJECUTAR EL PROYECTO
1. Clonar el repositorio.
2. Verificar que Java 21 esté instalado.
3. Abrir el proyecto en el IDE de preferencia.
4. Ejecutar la aplicación.

La API estará disponible en: http://localhost:8080


ESTADO DEL PROYECTO
El proyecto se encuentra actualmente en desarrollo. Los productos se almacenan en memoria, por lo que los cambios son temporales y se pierden al reiniciar la aplicación.
En futuras actualizaciones se implementará la persistencia mediante Spring Data JPA y MySQL.