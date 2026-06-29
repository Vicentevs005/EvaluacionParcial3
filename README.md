# Sistema de Descuentos - Arquitectura de Microservicios

## 1) Contexto / Dominio del proyecto

Este proyecto implementa una arquitectura de microservicios para un sistema de descuentos.  

El objetivo es gestionar usuarios, catálogos, ubicaciones y descuentos de forma desacoplada, con registro de servicios vía Eureka y entrada unificada mediante Gateway.

El sistema permite, entre otros casos de uso:

- Registrar y consultar usuarios.
- Administrar catálogos (franquicias y tipos de descuento).
- Gestionar ubicaciones (regiones y comunas).
- Crear y aplicar descuentos.
- Consultar integraciones externas.

---



## 2) Participantes

- SAUL ABRAHAM CHACON COLINA
- FRANCO SEBASTIAN PACHECO SILVA
- VICENTE ANDRES VIDAL SOTO

---



## 3) Microservicios implementados



### Servicios de plataforma

- `discovery-service` (Eureka Server) - Puerto `8761`
- `gateway-service` (API Gateway) - Puerto `8080`



### Servicios de negocio

- `usuarios-service` - Puerto `8081`
- `descuentos-service` - Puerto `8082`
- `ubicaciones-service` - Puerto `8083`
- `catalogos-service` - Puerto `8084`
- `integraciones-service` - Puerto `8085`

---



## 4) Rutas principales del Gateway

Base URL Gateway: `http://localhost:8080`

- `/api/v1/usuarios/`
- `/api/v1/descuentos/`
- `/api/v1/ubicaciones/`
- `/api/v1/catalogos/`
- `/api/v1/integraciones/`

Rutas internas (cuando aplica comunicación entre servicios):

- `/internal/v1/usuarios/`
- `/internal/v1/descuentos/`
- `/internal/v1/ubicaciones/`
- `/internal/v1/catalogos/`
- `/internal/v1/integraciones/`

---



## 5) Documentación Swagger



### Swagger UI local

- Gateway: `http://localhost:8080/swagger-ui.html`
- Usuarios: `http://localhost:8081/swagger-ui.html`
- Descuentos: `http://localhost:8082/swagger-ui.html`
- Ubicaciones: `http://localhost:8083/swagger-ui.html`
- Catálogos: `http://localhost:8084/swagger-ui.html`
- Integraciones: `http://localhost:8085/swagger-ui.html`



### OpenAPI JSON

- Gateway: `http://localhost:8080/v3/api-docs`
- Usuarios: `http://localhost:8081/v3/api-docs`
- Descuentos: `http://localhost:8082/v3/api-docs`
- Ubicaciones: `http://localhost:8083/v3/api-docs`
- Catálogos: `http://localhost:8084/v3/api-docs`
- Integraciones: `http://localhost:8085/v3/api-docs`

---



## 6) Instrucciones básicas de ejecución



## 6.1 Ejecución local (sin Docker)



### Prerrequisitos

- Java 21
- Maven
- MySQL activo (ejemplo: Laragon/phpMyAdmin)
- Bases de datos creadas:
- `usuarios_db`
- `descuentos_db`
- `ubicaciones_db`
- `catalogos_db`



### Ejecucion manual por servicio

1. Levantar `discovery-service`
2. Levantar `gateway-service`
3. Levantar servicios de negocio `usuarios`, `descuentos`, `ubicaciones`, `catalogos`, `integraciones`)

Ejemplo por servicio:

```bash
mvn spring-boot:run
```

## Ejecucion con Docker Compose

### Prerrequisitos
- Docker Desktop (Windows/Mac) o Docker Engine (Linux) instalado y en ejecucion.
- MySQL externo activo y accesible desde Docker.
- Bases de datos creadas:
  - `usuarios_db`
  - `descuentos_db`
  - `ubicaciones_db`
  - `catalogos_db`
- Usuario con permisos sobre esas bases (`ms_user` / `ms_pass_123`).

### Variables de entorno opcionales
Si no defines variables, se usan estos valores por defecto:
- `DB_HOST=host.docker.internal`
- `DB_PORT=3306`
- `DB_USER=ms_user`
- `DB_PASS=ms_pass_123`

#### PowerShell (Windows)
```powershell
$env:DB_HOST="host.docker.internal"
$env:DB_PORT="3306"
$env:DB_USER="ms_user"
$env:DB_PASS="ms_pass_123"