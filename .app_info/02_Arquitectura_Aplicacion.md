# 2. Arquitectura de la Aplicación (Hexagonal)

El backend está diseñado siguiendo el patrón de **Arquitectura Hexagonal (Puertos y Adaptadores)**. El objetivo principal es que la lógica de negocio (Dominio) sea completamente independiente del framework (Spring) y de la base de datos (Oracle).

## 2.1. Estructura de Módulos (Scaffolding)
El proyecto se divide en 4 submódulos Maven:

```text
WUPI/
├── domain/         (Núcleo: Entidades puras e Interfaces. Cero dependencias externas).
├── application/    (Casos de uso: Servicios que orquestan el dominio).
├── infrastructure/ (Adaptadores: Implementación de BD con Hibernate/JPA).
└── web-api/        (Puerta de entrada: Controladores REST (Spring Boot)).