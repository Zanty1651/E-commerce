# Wishlist API - E-Commerce Prueba Técnica

Esta es una API RESTful desarrollada con Java y Spring Boot para gestionar la lista de deseos de un E-commerce. Fue diseñada con un enfoque de código limpio y simple, evitando sobre-arquitectura.

## Arquitectura

Se siguió estrictamente una arquitectura por capas basada en paquetes:
* **config**: Contiene la configuración de Interceptores y WebMVC.
* **controller**: Puntos de entrada REST.
* **dto**: Objetos de transferencia para desacoplar las entidades de la capa web.
* **entity**: Modelos de base de datos mapeados con JPA.
* **exception**: Manejo globalizado de errores.
* **interceptor**: Lógica de interceptación para proteger rutas de manera manual.
* **repository**: Interfaces de Spring Data JPA.
* **security**: Generación y validación de tokens.
* **service**: Lógica de negocio.

### JWT sin Spring Security
Para mantener la simplicidad, **NO** se incluyó Spring Security. 
La seguridad se implementa mediante un filtro manual (`JwtInterceptor`). Este interceptor revisa que la cabecera `Authorization` contenga un token válido de tipo Bearer. Si es válido, extrae el `username` del Payload y lo inyecta en el objeto `HttpServletRequest` para que los controladores sepan quién está haciendo la petición.

## Despliegue Local

### 1. Requisitos Previos
* Java 17
* Maven
* MySQL Server (corriendo en el puerto 3306)

### 2. Configurar la Base de Datos
En tu gestor de base de datos MySQL (por ejemplo, DBeaver o Workbench), asegúrate de que el usuario de conexión tenga permisos suficientes.
El archivo `application.yaml` tiene configurado `spring.jpa.hibernate.ddl-auto: update` y `createDatabaseIfNotExist=true` en la URL. Esto significa que **Spring Boot creará la base de datos `wishlist_db` y todas las tablas automáticamente** al correr por primera vez.

### 3. Precarga de Datos (Opcional pero Recomendado)
Dado que no existe un módulo de registro de usuarios ni de creación de productos, corre este script SQL directamente en la base de datos `wishlist_db` luego de que la aplicación haya inicializado (para que las tablas existan):

```sql
-- Crear un usuario de prueba (contraseña sin encriptar como exige la prueba)
INSERT INTO users (username, password) VALUES ('cliente1', '12345');

-- Crear productos de prueba
INSERT INTO products (name, price, stock) VALUES ('Laptop Gamer', 1500.00, 10);
INSERT INTO products (name, price, stock) VALUES ('Mouse Inalámbrico', 25.00, 50);
INSERT INTO products (name, price, stock) VALUES ('Teclado Mecánico', 80.00, 0); -- Stock cero para probar la regla de negocio