# 🏦 Microservicios Bancarios — TCS

Sistema bancario completo construido con **Domain-Driven Design (DDD)**, dos microservicios Spring Boot independientes, un frontend Angular y mensajería asíncrona con RabbitMQ.

Autor: Franklin Rochina
---

## 📋 Tabla de Contenidos

- [🏦 Microservicios Bancarios — TCS](#-microservicios-bancarios--tcs)
  - [Autor: Franklin Rochina](#autor-franklin-rochina)
  - [📋 Tabla de Contenidos](#-tabla-de-contenidos)
  - [🏗 Arquitectura](#-arquitectura)
  - [🛠 Stack Tecnológico](#-stack-tecnológico)
  - [✅ Prerrequisitos](#-prerrequisitos)
  - [⚙️ Variables de Entorno](#️-variables-de-entorno)
  - [🚀 Levantar el Proyecto](#-levantar-el-proyecto)
    - [Con Docker Compose (recomendado)](#con-docker-compose-recomendado)
    - [URLs de acceso](#urls-de-acceso)
    - [Parar y limpiar](#parar-y-limpiar)
  - [📡 API Reference](#-api-reference)
    - [ms-clientes — `http://localhost:8081`](#ms-clientes--httplocalhost8081)
    - [ms-cuentas — `http://localhost:8082`](#ms-cuentas--httplocalhost8082)
      - [Cuentas](#cuentas)
      - [Movimientos](#movimientos)
      - [Reportes](#reportes)
  - [🗄 Datos de Prueba Preinsertados](#-datos-de-prueba-preinsertados)
  - [📁 Estructura del Proyecto](#-estructura-del-proyecto)
    - [Capas DDD por microservicio](#capas-ddd-por-microservicio)
  - [🧪 Tests](#-tests)
  - [🐳 Comandos Docker Útiles](#-comandos-docker-útiles)

---

## 🏗 Arquitectura

```
┌─────────────────────────────────────────────────────────────────────┐
│                          Docker Network: tcs-network                 │
│                                                                      │
│  ┌────────────┐    ┌──────────────────┐   ┌──────────────────────┐  │
│  │  Frontend  │───▶│  ms-clientes     │   │  ms-cuentas          │  │
│  │  Angular   │    │  Spring Boot     │   │  Spring Boot         │  │
│  │  :4200     │    │  :8081           │   │  :8082               │  │
│  └────────────┘    └────────┬─────────┘   └──────────┬───────────┘  │
│                             │                        │              │
│                    ┌────────▼─────────┐   ┌──────────▼───────────┐  │
│                    │  db-clientes     │   │  db-cuentas          │  │
│                    │  MariaDB :3306   │   │  MariaDB :3307       │  │
│                    └──────────────────┘   └──────────────────────┘  │
│                                                                      │
│                    ┌──────────────────────────────────────────────┐  │
│                    │  RabbitMQ  AMQP::5672  │  UI::15672          │  │
│                    └──────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────────────┘
```

Cada microservicio tiene su **propia base de datos aislada**. La comunicación entre `ms-cuentas` y `ms-clientes` se realiza vía HTTP REST (para validaciones síncronas) y vía **eventos de dominio** publicados en RabbitMQ (para operaciones asíncronas).

---

## 🛠 Stack Tecnológico

| Capa           | Tecnología              | Versión        |
| -------------- | ----------------------- | -------------- |
| Backend        | Java + Spring Boot      | 21 / 3.4.2     |
| Frontend       | Angular                 | 21             |
| Base de datos  | MariaDB                 | 10.7           |
| Message broker | RabbitMQ                | 3 (management) |
| Contenedores   | Docker + Docker Compose | —              |
| Build backend  | Gradle                  | —              |
| Build frontend | npm                     | 11             |

---

## ✅ Prerrequisitos

Tener instalado en la máquina local:

- [Docker](https://docs.docker.com/get-docker/) ≥ 24
- [Docker Compose](https://docs.docker.com/compose/install/) v2 (incluido en Docker Desktop)
- Git

> No es necesario tener Java, Node ni Gradle instalados localmente; todo corre dentro de los contenedores.

---

## ⚙️ Variables de Entorno

El proyecto usa un archivo `.env` en la raíz. Copia la plantilla y rellena los valores:

```bash
cp .env.example .env
```

| Variable               | Descripción                            | Valor por defecto |
| ---------------------- | -------------------------------------- | ----------------- |
| `DB_ROOT_PASSWORD`     | Contraseña root de MariaDB             | — (obligatoria)   |
| `DB_CLIENTES_NAME`     | Nombre de la base de datos de clientes | `db_clientes`     |
| `DB_CLIENTES_USER`     | Usuario de la BD de clientes           | — (obligatoria)   |
| `DB_CLIENTES_PASSWORD` | Contraseña de la BD de clientes        | — (obligatoria)   |
| `DB_CLIENTES_PORT`     | Puerto expuesto de la BD clientes      | `3306`            |
| `DB_CUENTAS_NAME`      | Nombre de la base de datos de cuentas  | `db_cuentas`      |
| `DB_CUENTAS_USER`      | Usuario de la BD de cuentas            | — (obligatoria)   |
| `DB_CUENTAS_PASSWORD`  | Contraseña de la BD de cuentas         | — (obligatoria)   |
| `DB_CUENTAS_PORT`      | Puerto expuesto de la BD cuentas       | `3307`            |
| `RABBITMQ_USER`        | Usuario de RabbitMQ                    | `guest`           |
| `RABBITMQ_PASSWORD`    | Contraseña de RabbitMQ                 | `guest`           |
| `RABBITMQ_VHOST`       | Virtual host de RabbitMQ               | `/`               |
| `RABBITMQ_EXCHANGE`    | Exchange de eventos de dominio         | `domain_events`   |
| `RABBITMQ_MAX_RETRIES` | Máximo de reintentos de publicación    | `5`               |
| `RABBITMQ_PORT`        | Puerto AMQP de RabbitMQ                | `5672`            |
| `RABBITMQ_MGMT_PORT`   | Puerto UI de administración RabbitMQ   | `15672`           |
| `MS_CLIENTES_PORT`     | Puerto expuesto del ms-clientes        | `8081`            |
| `MS_CUENTAS_PORT`      | Puerto expuesto del ms-cuentas         | `8082`            |
| `FRONTEND_PORT`        | Puerto expuesto del frontend Angular   | `4200`            |
| `APP_DEBUG`            | Logs detallados de la aplicación       | `false`           |

---

## 🚀 Levantar el Proyecto

### Con Docker Compose (recomendado)

```bash
# 1. Clonar el repositorio
git clone <url-del-repositorio>
cd tcs

# 2. Copiar y rellenar las variables de entorno
cp .env.example .env
# Editar .env con tus credenciales

# 3. Levantar todos los servicios
docker compose up --build -d

# 4. Ver el estado de los servicios
docker compose ps

# 5. Ver los logs en tiempo real
docker compose logs -f
```

El proceso de arranque respeta dependencias: las bases de datos y RabbitMQ deben estar `healthy` antes de que arranquen los microservicios, y los microservicios deben estar `healthy` antes del frontend.

### URLs de acceso

| Servicio         | URL                    |
| ---------------- | ---------------------- |
| Frontend Angular | http://localhost:4200  |
| ms-clientes API  | http://localhost:8081  |
| ms-cuentas API   | http://localhost:8082  |
| RabbitMQ UI      | http://localhost:15672 |

### Parar y limpiar

```bash
# Parar servicios
docker compose down

# Parar y eliminar volúmenes (elimina datos de BD)
docker compose down -v
```

---

## 📡 API Reference

> Importar `Aplicacion Postman.json` en Postman para tener todos los ejemplos listos.

### ms-clientes — `http://localhost:8081`

| Método   | Endpoint             | Descripción                      | Cuerpo    |
| -------- | -------------------- | -------------------------------- | --------- |
| `GET`    | `/api/clientes`      | Lista todos los clientes         | —         |
| `GET`    | `/api/clientes/{id}` | Obtiene un cliente por ID (UUID) | —         |
| `POST`   | `/api/clientes`      | Crea un nuevo cliente            | ver abajo |
| `PUT`    | `/api/clientes/{id}` | Actualiza un cliente             | ver abajo |
| `DELETE` | `/api/clientes/{id}` | Elimina un cliente               | —         |

**POST / PUT `/api/clientes`**
```json
{
  "id": "c0eebc99-9c0b-4ef8-bb6d-6bb9bd380a10",
  "nombre": "Jose Lema",
  "genero": "Masculino",
  "edad": 30,
  "direccion": "Otavalo sn y principal",
  "telefono": "098254785",
  "contrasena": "1234",
  "estado": true
}
```
> ⚠️ El campo `id` es **obligatorio** en el POST y debe ser un UUID válido.

---

### ms-cuentas — `http://localhost:8082`

#### Cuentas

| Método   | Endpoint                      | Descripción                   | Cuerpo    |
| -------- | ----------------------------- | ----------------------------- | --------- |
| `GET`    | `/api/cuentas`                | Lista todas las cuentas       | —         |
| `GET`    | `/api/cuentas/{numeroCuenta}` | Obtiene una cuenta por número | —         |
| `POST`   | `/api/cuentas`                | Crea una nueva cuenta         | ver abajo |
| `PUT`    | `/api/cuentas/{numeroCuenta}` | Actualiza una cuenta          | ver abajo |
| `DELETE` | `/api/cuentas/{numeroCuenta}` | Elimina una cuenta            | —         |

**POST `/api/cuentas`**
```json
{
  "numeroCuenta": "999001",
  "tipoCuenta": "Ahorro",
  "saldoInicial": 2000.00,
  "estado": true,
  "clienteId": "c0eebc99-9c0b-4ef8-bb6d-6bb9bd380a01"
}
```

#### Movimientos

| Método | Endpoint           | Descripción                               | Cuerpo    |
| ------ | ------------------ | ----------------------------------------- | --------- |
| `GET`  | `/api/movimientos` | Lista todos los movimientos               | —         |
| `POST` | `/api/movimientos` | Registra un movimiento (débito o crédito) | ver abajo |

**POST `/api/movimientos`**
```json
{
  "numeroCuenta": "478758",
  "valor": "-575"
}
```
> El campo `valor` es un **string numérico**. Negativo = débito, positivo = depósito. El sistema calcula el nuevo saldo automáticamente y lo valida contra el saldo disponible.

#### Reportes

| Método | Endpoint                                                   | Descripción                                    |
| ------ | ---------------------------------------------------------- | ---------------------------------------------- |
| `GET`  | `/api/reportes?clienteId=...&fechaInicio=...&fechaFin=...` | Estado de cuenta por cliente y rango de fechas |

**Parámetros de query**

| Parámetro     | Tipo          | Ejemplo                                |
| ------------- | ------------- | -------------------------------------- |
| `clienteId`   | UUID (string) | `c0eebc99-9c0b-4ef8-bb6d-6bb9bd380a01` |
| `fechaInicio` | ISO 8601      | `2020-01-01T00:00:00Z`                 |
| `fechaFin`    | ISO 8601      | `2026-12-31T23:59:59Z`                 |

---

## 🗄 Datos de Prueba Preinsertados

Los scripts `init-clientes.sql` e `init-cuentas.sql` se ejecutan automáticamente al iniciar los contenedores de bases de datos.

**Clientes**

| ID                 | Nombre             | Contraseña |
| ------------------ | ------------------ | ---------- |
| `c0eebc99-...-a01` | Jose Lema          | `1234`     |
| `c0eebc99-...-a02` | Marianela Montalvo | `5678`     |
| `c0eebc99-...-a03` | Juan Osorio        | `1245`     |

**Cuentas**

| Número   | Tipo      | Saldo   | Cliente            |
| -------- | --------- | ------- | ------------------ |
| `478758` | Ahorro    | 2000.00 | Jose Lema          |
| `225487` | Corriente | 100.00  | Marianela Montalvo |
| `495878` | Ahorros   | 0.00    | Juan Osorio        |
| `496825` | Ahorros   | 540.00  | Marianela Montalvo |
| `585545` | Corriente | 1000.00 | Jose Lema          |

---

## 📁 Estructura del Proyecto

```
tcs/
├── docker-compose.yml            # Orquestación de todos los servicios
├── .env.example                  # Plantilla de variables de entorno
├── init-clientes.sql             # Script DDL + datos de prueba (BD clientes)
├── init-cuentas.sql              # Script DDL + datos de prueba (BD cuentas)
├── Aplicacion Postman.json       # Colección Postman completa
│
├── java-ddd-skeleton/            # Monorepo Gradle del backend
│   ├── settings.gradle           # Módulos: shared, microservicio-clientes, microservicio-cuentas
│   ├── build.gradle              # Dependencias raíz (Spring Boot 3.4.2, Java 21)
│   ├── shared/                   # Código compartido (DomainEvent, CommandBus, QueryBus…)
│   ├── microservicio-clientes/   # Servicio de Clientes (puerto 8081)
│   │   └── src/
│   │       ├── main/…            # Dominio, Aplicación, Infraestructura
│   │       └── test/…            # Tests unitarios con Object Mothers
│   └── microservicio-cuentas/    # Servicio de Cuentas + Movimientos + Reportes (puerto 8082)
│       └── src/
│           ├── main/…
│           └── test/…
│
└── frontend/                     # SPA Angular 21
    ├── src/app/                  # Módulos, componentes y servicios
    └── nginx.conf                # Configuración Nginx para producción
```

### Capas DDD por microservicio

```
src/main/
└── com/devsoftec/jaap/<bounded-context>/
    ├── <aggregate>/
    │   ├── domain/           # Entidades, Value Objects, repositorios (puertos)
    │   ├── application/      # Casos de uso (Commands / Queries / Handlers)
    │   └── infrastructure/   # Controladores REST, repositorios JPA, eventos RabbitMQ
    └── shared/               # Utilidades transversales del microservicio
```

---

## 🧪 Tests

Los tests unitarios usan el patrón **Object Mother** para la creación de fixtures.

```bash
# Ejecutar tests del backend desde la carpeta java-ddd-skeleton
cd java-ddd-skeleton
./gradlew test

# Ver reporte HTML de resultados
open build/reports/tests/test/index.html
```

Los tests están organizados por módulo en `src/test/` de cada microservicio.

---

## 🐳 Comandos Docker Útiles

```bash
# Ver logs de un servicio en particular
docker compose logs -f ms-clientes
docker compose logs -f ms-cuentas

# Reconstruir solo un servicio
docker compose up --build -d ms-clientes

# Acceder a la base de datos de clientes
docker exec -it tcs-db-clientes mariadb -u<DB_CLIENTES_USER> -p<DB_CLIENTES_PASSWORD> db_clientes

# Health check manual de los microservicios
curl http://localhost:8081/actuator/health
curl http://localhost:8082/actuator/health
```
