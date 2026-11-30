# JAVA API REST

API REST desarrollada con Spring Boot para la gestión de productos y categorías de una tienda. Permite realizar operaciones CRUD sobre productos, consultar información del inventario y realizar búsquedas y filtros.

## Tecnologías utilizadas

- **Java 21**
- **Spring Boot 4.2.0**
- **Maven**
- **Spring Data JPA**
- **Hibernate**
- **MySQL**
- **Lombok**

## Requisitos previos

Para ejecutar el proyecto se necesita:

- Java 21 o superior compatible.
- MySQL en ejecución en el puerto 3306.
- Maven (incluye Maven Wrapper).

## Configuración

La conexión con MySQL se configura en:

`src/main/resources/application.properties`

Configuración utilizada:

```properties
spring.application.name=tienda

spring.datasource.url=jdbc:mysql://localhost:3306/tienda
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
```

Si se utilizan credenciales diferentes, se deben modificar `spring.datasource.username` y `spring.datasource.password`.

La propiedad `spring.jpa.hibernate.ddl-auto=validate` hace que Hibernate compruebe que las tablas existentes sean compatibles con las entidades del proyecto. No crea ni modifica automáticamente las tablas.

## Ejecución

1. Ubicarse en el directorio raíz del proyecto.
2. Ejecutar Spring Boot mediante Maven Wrapper.

En Linux:

```bash
./mvnw spring-boot:run
```

En Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Una vez iniciada correctamente la aplicación, la API estará disponible en:

```text
http://localhost:8080
```

## Endpoints REST

### Productos

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/productos` | Obtiene todos los productos. |
| GET | `/productos/{id}` | Obtiene un producto por su ID. |
| GET | `/productos/categoria/{categoria}` | Obtiene productos de una categoría. |
| GET | `/productos/stock-bajo` | Consulta productos con stock bajo. |
| GET | `/productos/valor-inventario` | Obtiene el valor del inventario. |
| GET | `/productos/con-categoria` | Obtiene productos junto con su información de categoría. |
| POST | `/productos` | Registra un nuevo producto. |
| PUT | `/productos/{id}` | Actualiza un producto existente. |
| DELETE | `/productos/{id}` | Elimina un producto. |

### Búsquedas y filtros de productos

El endpoint `GET /productos` también permite realizar consultas mediante parámetros:

| Parámetro | Descripción |
|---|---|
| `nombre` | Busca productos por nombre. |
| `min` y `max` | Filtra productos por rango de precios. |
| `orden` | Permite ordenar los productos por precio. |

### Categorías

| Método | Endpoint | Descripción |
|---|---|---|
| GET | `/categorias` | Obtiene todas las categorías. |
| GET | `/categorias/{id}/productos` | Obtiene los productos asociados a una categoría. |

## Estructura del proyecto

El código fuente está organizado en capas para separar responsabilidades:

```text
com.techlab.tienda/
├── controller/   # Controladores REST y endpoints
├── dto/          # Objetos de transferencia de datos
├── exception/    # Excepciones personalizadas y manejo global
├── model/        # Entidades JPA
├── repository/   # Acceso a la base de datos
├── service/      # Lógica de negocio
└── util/         # Clases auxiliares y validaciones
```
---
