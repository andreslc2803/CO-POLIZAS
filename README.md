# Polizas API

API REST desarrollada con Spring Boot para la gestión de pólizas y riesgos.

## Tecnologías

- Java 17+
- Spring Boot
- Spring Data JPA
- SQL Server
- Maven

---

# 1. Requisitos

Antes de ejecutar el proyecto debes tener instalado:

- Java JDK 17 o superior
- Maven
- SQL Server
- Postman o similar para pruebas

---

# 2. Configuración de Base de Datos

Crear una base de datos:

```
polizas_db
```

Configurar el archivo:

```
src/main/resources/application.properties
```

Ejemplo:

```
spring.datasource.url=jdbc:sqlserver://localhost:1433;databaseName=polizas_db
spring.datasource.username=sa
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
```

Ejecutar el script SQL incluido en el proyecto para crear las tablas.

---

# 3. Ejecutar el Proyecto

Desde la raíz del proyecto ejecutar:

```
mvn spring-boot:run
```

La API iniciará en:

```
http://localhost:8080
```

---

# 4. Endpoints

## header
Agregar este header a todas las peticiones
x-api-key: 123456

## 1. Listar pólizas

Obtiene todas las pólizas filtradas por tipo y estado.

### Endpoint

```
GET /polizas
```

### Parámetros

| Parámetro | Tipo | Descripción |
|--------|------|-------------|
| tipo | string | Tipo de póliza |
| estado | string | Estado de la póliza |

### Ejemplo

```
http://localhost:8080/polizas?tipo=INDIVIDUAL&estado=CANCELADA
```

### Respuesta esperada

```
[
    {
        "id": 1,
        "tipo": "INDIVIDUAL",
        "estado": "CANCELADA",
        "canonMensual": 1030000.0,
        "prima": 1.236E7,
        "vigenciaMeses": 12
    }
]
```

---

## 2. Obtener riesgos de una póliza

Retorna todos los riesgos asociados a una póliza.

### Endpoint

```
GET /polizas/{polizaId}/riesgos
```

### Ejemplo

```
http://localhost:8080/polizas/1/riesgos
```

### Respuesta esperada

```
[
    {
        "id": 1,
        "estado": "CANCELADO"
    }
]
```

---

## 3. Renovar póliza

Actualiza el canon mensual usando el IPC y recalcula la prima.

### Endpoint

```
POST /polizas/{polizaId}/renovar
```

### ejemplo
http://localhost:8080/polizas/4/renovar?ipc=0.10

### Resultado esperado

```
{
    "id": 4,
    "tipo": {
        "id": 1,
        "nombre": "INDIVIDUAL"
    },
    "estado": {
        "id": 2,
        "nombre": "RENOVADA"
    },
    "canonMensual": 1217237.7775,
    "prima": 1.4606853330000002E7,
    "vigenciaMeses": 12,
    "riesgos": []
}
```

---

## 4. Cancelar póliza

Cancela la póliza y todos sus riesgos asociados.

### Endpoint

```
POST /polizas/{polizaId}/cancelar
```

### Ejemplo

```
http://localhost:8080/polizas/1/cancelar
```

### Resultado esperado

```
{
    "id": 1,
    "tipo": {
        "id": 1,
        "nombre": "INDIVIDUAL"
    },
    "estado": {
        "id": 1,
        "nombre": "CANCELADA"
    },
    "canonMensual": 1030000.0,
    "prima": 1.236E7,
    "vigenciaMeses": 12,
    "riesgos": [
        {
            "id": 1,
            "estado": {
                "id": 1,
                "nombre": "CANCELADO"
            }
        }
    ]
}
```

---

## 5. Agregar riesgo a póliza

Crea un nuevo riesgo asociado a una póliza.

### Endpoint

```
POST /polizas/{polizaId}/riesgos
```

### Ejemplo

```
http://localhost:8080/polizas/3/riesgos
```

### Resultado esperado

```
{
    "id": 34,
    "estado": {
        "id": 2,
        "nombre": "ACTIVO"
    }
}
```

Reglas:

- Una póliza de tipo INDIVIDUAL solo puede tener un riesgo

---

## 6. Cancelar riesgo

Cambia el estado de un riesgo a CANCELADO.

### Endpoint

```
POST /riesgos/{riesgoId}/cancelar
```

### Ejemplo

```
http://localhost:8080/riesgos/1/cancelar
```

### Resultado esperado

```
{
    "id": 1,
    "estado": {
        "id": 1,
        "nombre": "CANCELADO"
    }
}
```
---

## 7. Mock

Mock externo.

### Endpoint

```
POST /core-mock/evento
```

### Ejemplo

```
http://localhost:8080/core-mock/evento
```
### BODY
{
    "evento": "ACTUALIZACION",
    "polizaId": 1
}

### Resultado esperado

```
Evento recibido
```

---

# 5. Reglas de Negocio

1. Una póliza INDIVIDUAL solo puede tener un riesgo.
2. Una póliza cancelada no puede renovarse.
3. Al cancelar una póliza todos sus riesgos se cancelan.
4. Al agregar un riesgo su estado inicial es ACTIVO.

---

# 6. Pruebas

Las pruebas pueden realizarse usando:

- Postman
- Insomnia
- Curl

---

# 7. Autor

Proyecto desarrollado como prueba técnica backend.

