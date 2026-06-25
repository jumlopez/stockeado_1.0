# Proyecto Stockeado

## 1. Descripción General

**Stockeado** es una aplicación de backend desarrollada en Java con Spring Boot, diseñada para gestionar de forma eficiente el inventario de productos. Permite realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) sobre productos, categorías, proveedores y usuarios, sentando las bases para un sistema de gestión de stock completo.

El proyecto está estructurado para ser escalable, robusto y fácil de mantener, utilizando para ello un conjunto de tecnologías modernas y buenas prácticas de desarrollo.

## 2. Tecnologías Utilizadas

- **Java 17**: Versión del lenguaje de programación.
- **Spring Boot 3**: Framework principal para la creación de la aplicación y la gestión de dependencias.
- **Spring Web**: Para la creación de los endpoints de la API REST.
- **Spring Data JPA**: Para la persistencia de datos y la comunicación con la base de datos de forma simplificada.
- **Hibernate**: Implementación de JPA para el mapeo objeto-relacional (ORM).
- **H2 Database (o la base de datos que tengas configurada)**: Base de datos en memoria para un desarrollo y pruebas rápidas.
- **Lombok**: Para reducir el código repetitivo (boilerplate) en las entidades y otros modelos.
- **Maven**: Herramienta para la gestión de dependencias y construcción del proyecto.

## 3. Modelo de Datos Relacional

El sistema se basa en un modelo relacional con las siguientes entidades principales:

### `Product`
Representa un artículo en el inventario.

- `id`: Identificador único (Clave primaria).
- `name`: Nombre del producto.
- `description`: Descripción detallada.
- `price`: Precio del producto.
- `stock`: Cantidad disponible en inventario.
- `barcode`: Código de barras.
- `sku`: Stock Keeping Unit.
- `quantity`: Cantidad (puede ser redundante con `stock`, a revisar según lógica de negocio).
- `unit`: Unidad de medida (ej. "unidades", "kg").
- `location`: Ubicación física en el almacén.
- `entryDate`: Fecha de ingreso del producto.
- `notes`: Notas adicionales.
- `category`: Relación **Muchos a Uno** con `Category`. Un producto pertenece a una categoría.
- `supplier`: Relación **Muchos a Uno** con `Supplier`. Un producto es provisto por un proveedor.

### `Category`
Agrupa los productos según su tipo.

- `id`: Identificador único (Clave primaria).
- `name`: Nombre de la categoría (ej. "Electrónica", "Ropa").
- `description`: Descripción de la categoría.

### `Supplier`
Almacena la información de los proveedores.

- `id`: Identificador único (Clave primaria).
- `name`: Nombre del proveedor.
- `contactName`: Nombre del contacto principal.
- `phone`: Teléfono de contacto.
- `email`: Correo electrónico.

### `User`
Gestiona los usuarios que pueden acceder al sistema.

- `id`: Identificador único (Clave primaria).
- `username`: Nombre de usuario para el login.
- `password`: Contraseña (debe ser hasheada en un entorno de producción).
- `role`: Rol del usuario (ej. "ADMIN", "USER") para gestionar permisos.

## 4. API Endpoints

La aplicación expone una API REST para interactuar con las entidades. Todos los endpoints se encuentran bajo el prefijo `/api`.

### Productos (`/api/products`)
- `GET /`: Obtiene todos los productos.
- `GET /{id}`: Obtiene un producto por su ID.
- `POST /`: Crea un nuevo producto.
- `PUT /{id}`: Actualiza un producto existente.
- `DELETE /{id}`: Elimina un producto.

### Categorías (`/api/categories`)
- `GET /`: Obtiene todas las categorías.
- `GET /{id}`: Obtiene una categoría por su ID.
- `POST /`: Crea una nueva categoría.
- `PUT /{id}`: Actualiza una categoría existente.
- `DELETE /{id}`: Elimina una categoría.

### Proveedores (`/api/suppliers`)
- `GET /`: Obtiene todos los proveedores.
- `GET /{id}`: Obtiene un proveedor por su ID.
- `POST /`: Crea un nuevo proveedor.
- `PUT /{id}`: Actualiza un proveedor existente.
- `DELETE /{id}`: Elimina un proveedor.

### Usuarios (`/api/users`)
- `GET /`: Obtiene todos los usuarios.
- `GET /{id}`: Obtiene un usuario por su ID.
- `POST /`: Crea un nuevo usuario.
- `PUT /{id}`: Actualiza un usuario existente.
- `DELETE /{id}`: Elimina un usuario.

## 5. Cómo Ejecutar el Proyecto

1.  Clonar el repositorio o tener el proyecto en tu máquina local.
2.  Asegurarse de tener Java 17 y Maven instalados.
3.  Abrir el proyecto en tu IDE de preferencia (como IntelliJ IDEA o VSCode).
4.  Ejecutar la clase principal `StockeadoApplication.java`.
5.  La aplicación se iniciará y estará disponible en `http://localhost:8080`.

Puedes usar herramientas como Postman o Insomnia para probar los endpoints de la API.
