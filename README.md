# API Gestión de Pólizas

Proyecto desarrollado en Spring Boot.

Tecnologías:
- Java 21
- Spring Boot
- SQL Server
- JPA

Endpoints:

GET /polizas
GET /polizas/{id}/riesgos
POST /polizas/{id}/renovar
POST /polizas/{id}/cancelar
POST /polizas/{id}/riesgos
POST /riesgos/{id}/cancelar

Seguridad:

Header obligatorio

x-api-key: 123456

Mock CORE

POST /core-mock/evento

Este endpoint simula el envío de eventos al CORE del sistema.
