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
GET /polizas?tipo=INDIVIDUAL&estado=ACTIVA
```

### Respuesta esperada

```
[
  {
    "id": 1,
    "canonMensual": 100000,
    "prima": 1200000,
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
GET /polizas/1/riesgos
```

### Respuesta esperada

```
[
  {
    "id": 1,
    "estado": {
      "id": 2,
      "nombre": "ACTIVO"
    }
  }
]
```

---

## 3. Renovar póliza

Actualiza el canon mensual usando el IPC y recalcula la prima.

### Endpoint

```
PUT /polizas/{polizaId}/renovar
```

### Body

```
{
  "ipc": 0.05
}
```

### Resultado esperado

```
{
  "id": 1,
  "canonMensual": 105000,
  "prima": 1260000
}
```

---

## 4. Cancelar póliza

Cancela la póliza y todos sus riesgos asociados.

### Endpoint

```
PUT /polizas/{polizaId}/cancelar
```

### Ejemplo

```
PUT /polizas/1/cancelar
```

### Resultado esperado

```
{
  "mensaje": "Póliza cancelada correctamente"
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
POST /polizas/3/riesgos
```

### Resultado esperado

```
{
  "id": 8,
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
PUT /riesgos/{riesgoId}/cancelar
```

### Ejemplo

```
PUT /riesgos/5/cancelar
```

### Resultado esperado

```
{
  "id": 5,
  "estado": {
    "id": 1,
    "nombre": "CANCELADO"
  }
}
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

