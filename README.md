# Programación Distribuida

Repositorio de prácticas y proyectos desarrollados durante la asignatura de **Programación Distribuida** en la **Universidad Central del Ecuador**.

## Objetivo

Este repositorio contiene ejercicios, laboratorios y aplicaciones desarrolladas durante el curso para comprender conceptos fundamentales de:

- Aplicaciones Web Java
- Servicios REST
- JSON
- Docker
- PostgreSQL
- Helidon
- Quarkus
- Spring Boot
- JPA / Hibernate
- MicroProfile
- Flyway
- Consul
- Service Discovery
- Health Checks
- Load Balancing
- Arquitecturas Distribuidas

---

# Estructura del Proyecto

```text
prog-distribuida
│
├── web01
├── web02
├── web03
├── app-authors
├── app-books
├── app-customers
│
├── gradle
├── gradlew
├── gradlew.bat
└── settings.gradle.kts
```

---

# Proyecto: web01

Aplicación web básica desplegada en Apache Tomcat.

## Tecnologías

- Java
- Servlets
- JSP
- Apache Tomcat
- Gradle

## Conceptos aprendidos

- Aplicaciones Web Java
- Estructura de un proyecto web
- Despliegue WAR
- Configuración de Tomcat

---

# Proyecto: web02

Primer servicio REST desarrollado con RESTEasy y Undertow.

## Tecnologías

- RESTEasy
- Undertow
- Java
- Gradle

## Conceptos aprendidos

- Servicios REST
- Endpoints HTTP
- Parámetros de ruta
- Serialización JSON

## Endpoint

```http
GET /api/hola/{nombre}
```

## Ejemplo

```http
GET /api/hola/Jhonny
```

### Respuesta

```json
{
  "mensaje": "Hola Jhonny"
}
```

---

# Proyecto: web03

Microservicio desarrollado con Helidon conectado a PostgreSQL utilizando Docker.

## Tecnologías

- Helidon SE
- Docker
- PostgreSQL
- JDBC
- JSON-B

## Conceptos aprendidos

- Configuración externa con YAML
- Docker Compose
- Conexión a bases de datos
- Consultas SQL
- Generación automática de JSON

## Endpoint

```http
GET /books
```

## Ejemplo de respuesta

```json
[
  {
    "isbn": "978-01",
    "title": "Java"
  },
  {
    "isbn": "978-02",
    "title": "Cloud Native"
  }
]
```

---

# Proyecto: app-authors

Microservicio desarrollado con Quarkus para la gestión de autores.

## Tecnologías

- Quarkus
- JPA
- Hibernate ORM
- Panache Repository
- CDI
- PostgreSQL
- Flyway
- MicroProfile Config
- Consul

## Conceptos aprendidos

- Entidades JPA
- Repositorios con Panache
- Inyección de Dependencias
- Persistencia con Hibernate
- Migraciones con Flyway
- APIs REST
- Service Discovery
- Self Registration
- Health Checks

## Entidades

```text
Author
├── id
├── name
└── version

BookAuthor
├── bookIsbn
└── authorId
```

## Endpoints

Obtener todos los autores

```http
GET /authors
```

Obtener autor por ID

```http
GET /authors/{id}
```

Buscar autores por ISBN

```http
GET /authors/find/{isbn}
```

Health Check

```http
GET /ping
```

### Respuesta

```text
pong
```

## Ejemplo

```http
GET /authors/1
```

### Respuesta

```json
{
  "id": 1,
  "name": "Gabriel Garcia Marquez",
  "version": 1
}
```

## Consul

Registro automático del servicio mediante:

```java
AuthorsLifeCycle
```

Implementa:

- StartupEvent
- ShutdownEvent
- Service Registration
- Service Deregistration
- Health Checks

Consul utiliza el endpoint:

```http
GET /ping
```

para verificar periódicamente el estado del servicio.

---

# Proyecto: app-books

Microservicio desarrollado con Quarkus para la gestión de libros e inventario.

## Tecnologías

- Quarkus
- Hibernate ORM
- Panache Repository
- PostgreSQL
- Flyway
- JSON-B
- REST Client
- Consul
- SmallRye Stork

## Conceptos aprendidos

- Relaciones One-To-One
- Relaciones Many-To-Many
- DTOs
- Service Layer
- MicroProfile REST Client
- Service Discovery
- Load Balancing
- Round Robin
- Comunicación entre Microservicios
- Health Checks

## Entidades

### Book

```text
Book
├── isbn
├── title
├── price
└── version
```

### Inventory

```text
Inventory
├── sold
├── supplied
└── version
```

## Relaciones

### One-To-One

```text
Book
 │
 │ One-To-One
 ▼
Inventory
```

### Many-To-Many

```text
Book
 │
 │ Many-To-Many
 ▼
Author
```

## DTOs

```text
BookDto

AuthorDto
```

## Endpoints

```http
GET /books

GET /books/{isbn}

GET /books/test

GET /ping
```

## Comunicación entre Microservicios

```text
app-books
      │
      ▼

AuthorRestClient

      │
      ▼

app-authors
```

Implementado mediante:

```java
@RestClient
```

---

# Service Discovery

## Primera versión

```java
@RegisterRestClient(
    baseUri = "http://localhost:8070"
)
```

---

## Segunda versión

```java
@RegisterRestClient(
    baseUri = "stork://app-authors"
)
```

---

# Load Balancing con SmallRye Stork

## Descubrimiento estático

Configuración inicial:

```properties
quarkus.stork.app-authors.service-discovery.type=static

quarkus.stork.app-authors.service-discovery.address-list=localhost:8070,localhost:8071,localhost:8072

quarkus.stork.app-authors.load-balancer.type=round-robin
```

Instancias simuladas:

```text
localhost:8070

localhost:8071

localhost:8072
```

---

## Descubrimiento dinámico con Consul

Configuración final:

```properties
quarkus.stork.app-authors.service-discovery.type=consul

quarkus.stork.app-authors.service-discovery.consul-host=localhost

quarkus.stork.app-authors.service-discovery.consul-port=8500

quarkus.stork.app-authors.service-discovery.application=app-authors

quarkus.stork.app-authors.service-discovery.refresh-period=5s

quarkus.stork.app-authors.load-balancer.type=round-robin
```

---

## Round Robin

Distribuye automáticamente las peticiones entre múltiples instancias.

Ejemplo:

```text
Petición 1 → 8070

Petición 2 → 8071

Petición 3 → 8072

Petición 4 → 8070
```

---

# Proyecto: app-customers

Microservicio desarrollado con Spring Boot para explorar Service Discovery utilizando Spring Cloud Consul.

## Tecnologías

- Spring Boot
- Spring MVC
- Spring Cloud Consul Discovery
- Spring Actuator
- Tomcat Embebido

## Conceptos aprendidos

- Spring Boot
- Auto Configuration
- Spring MVC
- Actuator
- Health Checks
- Service Discovery
- Registro automático de servicios

## Configuración

```yaml
server:
  port: 8090

spring:
  application:
    name: app-customers

  cloud:
    consul:
      host: localhost
      port: 8500
```

## Registro Automático

Spring registra automáticamente el servicio en Consul mediante:

```text
spring-cloud-starter-consul-discovery
```

sin necesidad de implementar:

```java
AuthorsLifeCycle

BooksLifeCycle
```

## Health Check

Spring expone automáticamente:

```http
/actuator/health
```

Consul utiliza este endpoint para verificar el estado del servicio.

---

# Service Discovery

Durante el curso se implementaron tres enfoques.

## Comunicación directa

```text
app-books
      │
      ▼

localhost:8070
```

---

## Stork con lista estática

```text
app-books
      │
      ▼

Stork

      │
      ▼

8070

8071

8072
```

---

## Stork + Consul

```text
app-books
      │
      ▼

AuthorRestClient

      │
      ▼

Stork

      │
      ▼

Consul

      │
      ▼

app-authors
```

---

# Health Checks y Monitoreo

Consul monitorea todos los microservicios registrados mediante verificaciones periódicas.

Ejemplo:

```java
var checkOptions = new CheckOptions()
        .setHttp(checkUrl)
        .setInterval("10s")
        .setDeregisterAfter("10s");
```

Funciones:

- Verificar disponibilidad de los servicios.
- Marcar servicios como Passing o Critical.
- Eliminar automáticamente servicios sin respuesta.
- Mantener actualizado el catálogo de servicios.

Estado esperado:

```text
app-authors -> Passing

app-books -> Passing

consul -> Passing
```

---

# Arquitectura Final

```text
                 Consul
                    │
                    ▼

      app-authors (8070)

      app-authors (8071)

      app-authors (8072)

                    ▲
                    │

                  Stork

                    ▲
                    │

            AuthorRestClient

                    ▲
                    │

                app-books
```

Flujo:

```text
app-books
      │
      ▼

AuthorRestClient

      │
      ▼

Stork

      │
      ▼

Consul

      │
      ▼

app-authors
```

Consul mantiene el registro de servicios y Stork realiza el descubrimiento dinámico y balanceo de carga mediante Round Robin.

---

# Client-Side Discovery vs Server-Side Discovery

Durante las prácticas se implementaron dos enfoques para Service Discovery y Load Balancing.

## Client-Side Discovery

El cliente es responsable de descubrir los servicios disponibles y seleccionar la instancia que atenderá la petición.

Ejemplo implementado:

```text
app-books
      │
      ▼

AuthorRestClient

      │
      ▼

Stork

      │
      ▼

Consul

      │
      ▼

app-authors
```

Tecnologías utilizadas:

- Consul
- SmallRye Stork

Ventajas:

- Descubrimiento dinámico de servicios.
- Integración nativa con Quarkus.
- Balanceo de carga desde el cliente.
- Configuración sencilla para microservicios.

---

## Server-Side Discovery

Un balanceador de carga recibe las peticiones y decide qué instancia del servicio atenderá la solicitud.

Arquitectura:

```text
Cliente
      │
      ▼

Balanceador

      │
      ▼

Instancias disponibles
```

Tecnologías estudiadas:

- Caddy Server
- Traefik
- Nginx
- HAProxy

Ventajas:

- El cliente no necesita conocer las instancias.
- Balanceo centralizado.
- Menor complejidad para los consumidores.
- Fácil monitoreo y administración.

---

# Reverse Proxy y Load Balancing con Caddy

Se implementó un Reverse Proxy utilizando Caddy Server.

Configuración principal:

```caddy
{
    auto_https off
}

:9090 {

    handle_path /app-authors* {
        reverse_proxy http://127.0.0.1:8070 http://127.0.0.1:8071 {

            lb_policy round_robin

            health_uri /ping

            health_interval 10s
        }
    }

    handle_path /app-books* {
        reverse_proxy http://127.0.0.1:8081 {

            health_uri /ping

            health_interval 10s
        }
    }

}
```

## Conceptos aprendidos

- Reverse Proxy
- Health Checks
- Round Robin
- Server-Side Discovery
- Load Balancing

## Arquitectura

```text
Cliente
      │
      ▼

Caddy :9090

      │
      ├── app-authors :8070

      └── app-authors :8071
```

---

# Traefik

Se exploró Traefik como Reverse Proxy y Load Balancer para arquitecturas de microservicios.

Configuración inicial:

```yaml
api:
  insecure: true
  dashboard: true

entryPoints:
  http:
    address: ":7070"

  traefik:
    address: ":8888"
```

---

## Dashboard

Traefik proporciona una interfaz gráfica para monitorear la configuración y los servicios.

Acceso:

```text
http://localhost:8888/dashboard/
```

---

## Componentes observados

### Routers

Definen cómo se enrutan las solicitudes hacia los servicios.

### Services

Representan los servicios backend que recibirán las peticiones.

### Middlewares

Permiten interceptar y modificar peticiones o respuestas.

### EntryPoints

Puntos de entrada de Traefik.

Ejemplo:

```text
HTTP -> :7070

Dashboard -> :8888
```

---

## Conceptos aprendidos

- Reverse Proxy
- Load Balancing
- Dashboard de Monitoreo
- Routers
- Services
- Middlewares
- EntryPoints

---



# Base de Datos

## PostgreSQL

Base de datos utilizada:

```text
modelo-db
```

Ejecutada mediante Docker Compose.

## Principales tablas

```text
authors

books

inventory

books_authors
```

---

# Flyway

Migraciones gestionadas mediante:

```text
Flyway
```

Ejemplos:

```text
V1.0.1__crear_tabla_autores.sql

V1.0.2__crear_tabla_libros.sql

V1.0.3__crear_tabla_inventory.sql
```

Beneficios:

- Versionado de base de datos
- Migraciones automáticas
- Reproducibilidad del entorno

---

# Docker

Docker se utiliza para ejecutar la infraestructura de apoyo.

## PostgreSQL

```text
localhost:5432
```

## Adminer

```text
http://localhost:9080
```

## Consul

```text
http://localhost:8500
```

---

# Tecnologías Utilizadas

- Java 25
- Gradle
- PostgreSQL
- Docker
- Docker Compose
- Apache Tomcat
- RESTEasy
- Undertow
- Helidon
- Quarkus
- Spring Boot
- Spring MVC
- Hibernate ORM
- JPA
- Panache Repository
- CDI
- MicroProfile Config
- MicroProfile REST Client
- Flyway
- Consul
- Spring Cloud Consul Discovery
- SmallRye Stork
- JSON-B

---

# Autor

**Jhonny Eduardo Ninabanda Pambabay**

Universidad Central del Ecuador

Facultad de Ingeniería y Ciencias Aplicadas

Periodo Académico: 2026 - 2027

---

# Estado del Proyecto

✅ web01 implementado

✅ web02 implementado

✅ web03 implementado

✅ app-authors implementado

✅ app-books implementado

✅ app-customers implementado

✅ JPA / Hibernate

✅ Panache Repository

✅ DTOs

✅ Service Layer

✅ REST Client

✅ Flyway

✅ Consul

✅ Service Discovery

✅ Self Registration

✅ Health Checks

✅ Endpoint /ping

✅ Monitoreo de servicios con Consul

✅ Spring Cloud Consul Discovery

✅ SmallRye Stork

✅ Stork Service Discovery estático

✅ Stork Service Discovery dinámico

✅ Integración Stork + Consul

✅ Múltiples instancias de app-authors

✅ Round Robin

✅ Load Balancing

✅ Reverse Proxy

✅ Caddy Server

✅ Load Balancing con Caddy

✅ Traefik

✅ Dashboard de Traefik

✅ Client-Side Discovery

✅ Server-Side Discovery

✅ Health Checks en Balanceadores

---

**Continuando el aprendizaje de Arquitecturas Distribuidas, Microservicios, Service Discovery, Load Balancing y Cloud Native Java.**
