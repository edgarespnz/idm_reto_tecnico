# 🚀 Reactive Microservices Challenge: Product & Sales

Este proyecto consiste en una arquitectura de microservicios desarrollada con **Spring Boot 3.4** y **Java 17**, enfocada en la programación reactiva no bloqueante. El sistema permite la gestión de productos y el procesamiento de ventas con actualización de inventario en tiempo real a través de comunicación entre servicios.

## 🛠️ Tecnologías Utilizadas

* **Java 17** (LTS)
* **Spring Boot 3.4.2**
* **Spring WebFlux** (Programación Reactiva con Project Reactor)
* **Spring Data R2DBC** (Acceso a datos reactivo)
* **H2 Database** (Base de datos en memoria para persistencia reactiva)
* **Docker & Docker Compose** (Containerización y orquestación)
* **Lombok** (Reducción de código repetitivo)
* **Maven** (Gestión de dependencias)

---

## 🏗️ Arquitectura del Sistema

El ecosistema se compone de dos microservicios que se comunican de forma asíncrona mediante `WebClient`:

1.  **Product Service (`:8081`)**: Encargado del catálogo y control de stock.
2.  **Sales Service (`:8082`)**: Gestiona las transacciones. Al registrar una venta, solicita de forma reactiva la reducción de stock al servicio de productos.

---

## 🚀 Formas de Ejecución

### 🐳 Opción A: Usando Docker Compose (Recomendado)
Para levantar el entorno completo (servicios + bases de datos) con un solo comando:

### Requisitos previos
Contar con docker instalado y ejecutando.

```bash
docker-compose up --build
```

### 💻 Opción B: Ejecución Local (Sin Docker)

Si prefieres correr los servicios directamente en tu máquina, sigue estos pasos:

1. **Compilar el proyecto completo** (desde la raíz):
```bash
./mvnw clean install
 ```

2. **Iniciar Product Service:**
```bash
cd product-service
./mvnw spring-boot:run
 ```

3. **Iniciar Sales Service:**
```bash
cd sales-service
./mvnw spring-boot:run
 ```
*Nota: Al ejecutar localmente, el sales-service usará por defecto localhost:8081 para comunicarse con productos.*

# 📑 Documentación de la API

## 🧪 Pruebas con Postman

En la raíz hay un archivo llamado `postman.json` el cual representa la colección con los endpoints usados.

Para usarla:
1. Abre Postman.
2. Haz clic en **Import**.
3. Arrastra el archivo JSON de la colección.
4. ¡Listo! Ya tienes todos los endpoints configurados con ejemplos de body para probar el flujo completo.

### 📦 Product Service (Puerto 8081)
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/products` | Obtiene el flujo (**Flux**) de todos los productos. |
| GET | `/api/products/{id}` | Obtiene un producto específico (**Mono**). |
| POST | `/api/products` | Registra un nuevo producto en el catálogo. |
| PATCH | `/api/products/{id}/reduce-stock` | Reduce el stock (parámetro `quantity`). |
| DELETE | `/api/products/{id}` | Elimina un producto. |

---

### 💰 Sales Service (Puerto 8082)
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/api/sales` | Crea una venta y dispara la actualización de stock. |
| GET | `/api/sales` | Recupera el historial de ventas registradas. |

---

## 💡 Detalles de Implementación

- **Non-blocking I/O:**  
  Todo el flujo, desde el controlador hasta la base de datos (**R2DBC**), es no bloqueante para maximizar el rendimiento.


- **Configuración híbrida:**  
  Gracias al uso de `@Value` con valores por defecto, el sistema detecta si debe usar el nombre del servicio (**Docker**) o `localhost` (**Local**).


- **Resiliencia:**  
  Implementación de **WebClient** para manejar la comunicación inter-servicio de manera eficiente.

---

#### *Reto técnico desarrollado por Edgar Espinoza*