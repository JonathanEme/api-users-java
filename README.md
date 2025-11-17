# 🚀 api-users-java: API REST con Spring Boot 3 y JWT

Este proyecto es una API RESTful desarrollada con **Spring Boot 3** en Java, que gestiona recursos de **Usuarios** y **Posts**. Implementa seguridad mediante **JWT (JSON Web Tokens)** y utiliza **MySQL** como base de datos de persistencia.

---

## 🛠️ Stack Tecnológico

| Componente | Tecnología/Versión | Propósito |
| :--- | :--- | :--- |
| **Framework** | Spring Boot 3.3.4 | Desarrollo rápido de la aplicación. |
| **Lenguaje** | Java 17 | Lenguaje de programación base. |
| **Base de Datos** | MySQL | Persistencia de datos. |
| **ORM** | Spring Data JPA / Hibernate | Mapeo Objeto-Relacional. |
| **Seguridad** | Spring Security + JWT 0.11.5 | Autenticación y autorización. |
| **Build Tool** | Maven | Gestión de dependencias. |

---

## ⚙️ Configuración y Requisitos

### Requisitos Previos
Para configurar y ejecutar el proyecto, asegúrate de tener instalado:

* **Java JDK 17** (o superior)
* **Apache Maven** (para la compilación)
* Una instancia de **MySQL Server** (corriendo y accesible, por defecto en `localhost:3306`).

### Propiedades de Aplicación (`application.properties`)

El archivo `src/main/resources/application.properties` debe contener la siguiente configuración. Ajusta las credenciales de MySQL según tu entorno.

```properties
# 🌐 Configuración General
spring.application.name=api-users-java
server.port=8080

# 💾 Configuración de MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/api-users-java?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update

# 🔐 Configuración JWT
jwt.secret=your_secure_jwt_secret_key_long_enough
jwt.expiration=36000000 # 10 horas en milisegundos