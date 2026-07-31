# Biblioteca API

API REST para la gestión de libros y autores, desarrollada con Spring Boot.  
Curso: **Lenguaje de Programación 3** · Universidad Remington

---

## Integrantes

| Nombre completo | Rol |
|---|---|
| _(mariana viggiani)_ | Desarrollador |
| _(mariana ramos )_ | Desarrollador |
| _(kaleth guevara)_ | Desarrollador |


---

## Requisitos

| Herramienta | Versión mínima |
|---|---|
| Java JDK | 21 |
| Maven (o usar el wrapper incluido) | 3.9+ |
| Oracle Database XE | 21c |
| Git | cualquiera |

Asegúrate de tener Oracle XE corriendo en `localhost:1521` con el usuario y contraseña configurados en `application.properties` antes de iniciar la aplicación.

---

## Configuración de base de datos

En `src/main/resources/application.properties` ajusta las credenciales según tu entorno:

```properties
spring.datasource.url=jdbc:oracle:thin:@localhost:1521:XE
spring.datasource.username=akasa
spring.datasource.password=Pass12345678
```

---

## Pasos para ejecutar

1. Clona el repositorio:
   ```bash
   git clone <url-del-repositorio>
   cd biblioteca-api-actualizado/biblioteca-api
   ```

2. Compila e inicia la aplicación con el Maven wrapper incluido:
   ```bash
   ./mvnw spring-boot:run
   ```
   En Windows (CMD):
   ```cmd
   mvnw.cmd spring-boot:run
   ```

3. La API quedará disponible en: `http://localhost:8081`

---

## Endpoints

### General

| Método | Endpoint | Descripción | Código éxito |
|---|---|---|---|
| GET | `/` | Información general de la API | 200 |
| GET | `/api` | Índice de recursos disponibles | 200 |
| GET | `/api/salud` | Estado de salud del servicio | 200 |

### Libros — `/api/libros`

| Método | Endpoint | Descripción | Código éxito |
|---|---|---|---|
| GET | `/api/libros` | Listar todos los libros | 200 |
| GET | `/api/libros/{id}` | Obtener un libro por ID | 200 |
| GET | `/api/libros/disponibles` | Listar libros disponibles | 200 |
| GET | `/api/libros/buscar?titulo={texto}` | Buscar libros por título | 200 |
| POST | `/api/libros` | Crear un nuevo libro | 201 |
| PUT | `/api/libros/{id}` | Actualizar un libro completo | 200 |
| PATCH | `/api/libros/{id}/disponibilidad?estado={true\|false}` | Cambiar disponibilidad | 200 |
| DELETE | `/api/libros/{id}` | Eliminar un libro | 204 |

### Autores — `/api/autores`

| Método | Endpoint | Descripción | Código éxito |
|---|---|---|---|
| GET | `/api/autores` | Listar todos los autores | 200 |
| GET | `/api/autores/{id}` | Obtener un autor por ID | 200 |
| GET | `/api/autores/{id}/libros` | Listar libros de un autor | 200 |
| POST | `/api/autores` | Crear un nuevo autor | 201 |
| PUT | `/api/autores/{id}` | Actualizar un autor | 200 |
| DELETE | `/api/autores/{id}` | Eliminar un autor | 204 |

---

## Tecnologías

- Java 21
- Spring Boot 4.1.0
- Spring Data JPA + Hibernate
- Oracle Database XE (driver ojdbc11)
- Lombok
- Bean Validation (jakarta.validation)
- Spring Boot Actuator
