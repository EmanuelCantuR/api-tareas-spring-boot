# API REST de Tareas con Spring Boot

API REST para gestionar tareas, hecha con **Java 17** y **Spring Boot 3**.

## Qué hace

- Listar todas las tareas, con filtro por completadas o pendientes
- Ver una tarea por su id
- Crear, actualizar y eliminar tareas
- Marcar una tarea como completada o pendiente
- Validación de datos y respuestas de error en JSON (400 y 404)

## Tecnologías

- Java 17
- Spring Boot 3.3.5
- Spring Web y Spring Validation
- Maven
- JUnit 5 y MockMvc para las pruebas

Las tareas se guardan en memoria en esta versión, para probar la API sin
instalar una base de datos. El repositorio está separado del servicio y del
controlador, así que se puede cambiar después por JPA sin tocar el resto.

## Cómo correrla

Requisitos: Java 17 y Maven.

```bash
mvn spring-boot:run
```

La API queda en `http://localhost:8080`.

## Endpoints

| Método | Ruta | Qué hace |
| ------ | ---- | -------- |
| GET | `/api/tareas` | Lista todas las tareas |
| GET | `/api/tareas?completada=true` | Lista solo las completadas |
| GET | `/api/tareas/{id}` | Una tarea por id |
| POST | `/api/tareas` | Crea una tarea |
| PUT | `/api/tareas/{id}` | Actualiza una tarea |
| PATCH | `/api/tareas/{id}/completada` | Marca completada o pendiente |
| DELETE | `/api/tareas/{id}` | Elimina una tarea |

## Ejemplos

Crear una tarea:

```bash
curl -X POST http://localhost:8080/api/tareas \
  -H "Content-Type: application/json" \
  -d '{"titulo": "Probar la API", "descripcion": "Primera tarea"}'
```

Listar las pendientes:

```bash
curl "http://localhost:8080/api/tareas?completada=false"
```

Marcar una tarea como completada:

```bash
curl -X PATCH http://localhost:8080/api/tareas/1/completada \
  -H "Content-Type: application/json" \
  -d '{"completada": true}'
```

## Pruebas

```bash
mvn test
```
