# 3. Build y Empaquetado (Maven y Docker)

La gestión de dependencias y construcción se realiza mediante un proyecto **Maven Multi-módulo**.

## 3.1. Orquestación con `docker-compose.yml`
Este archivo YAML define la infraestructura como código.
*   Descarga la imagen de Oracle 12c.
*   Mapea el puerto `1521` para que sea accesible desde el host y desde otros contenedores (como nuestra app).
*   Asegura que el entorno de base de datos sea idéntico para todos los desarrolladores.

## 3.2. Jerarquía de los archivos `pom.xml`

1.  **POM Padre (`/pom.xml`):**
    *   Gestiona las versiones globales (Java 11, Spring Boot 2.7.x).
    *   Declara la lista de `<modules>` (hijos) para que se compilen en orden.
2.  **POM `domain`:** No tiene dependencias. Es código Java puro.
3.  **POM `infrastructure`:** 
    *   Depende de `domain`.
    *   Incluye dependencias de acceso a datos (`spring-boot-starter-data-jpa`, `ojdbc8`).
4.  **POM `web-api`:** 
    *   Depende de `infrastructure` (para poder inyectar las implementaciones en el arranque).
    *   Incluye dependencias web (`spring-boot-starter-web`).
    *   Contiene el plugin de empaquetado de Spring Boot (`spring-boot-maven-plugin`).

## 3.3. Empaquetado de la aplicación
Para construir todo el proyecto asegurando que los módulos se vean entre sí:
```bash
# Desde la raíz del proyecto
mvn clean install -DskipTests