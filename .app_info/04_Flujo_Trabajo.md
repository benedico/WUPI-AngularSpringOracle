# 4. Flujo de Trabajo y Ciclo de Vida

## 4.1. Rutina Diaria de Desarrollo
Para empezar a programar una nueva funcionalidad:
1. Abrir VSCode y cargar el DevContainer.
2. Levantar BD: `docker-compose up -d`.
3. Escribir código (ver 4.2).
4. Levantar servidor: `cd web-api && mvn spring-boot:run`.

## 4.2. ¿Dónde tocar el código? (Reglas)
*   ¿Nueva tabla/datos? -> Crear clase en `domain/model`, Interfaz en `domain/repository`.
*   ¿Consultas a BD? -> Implementar en `infrastructure/repository`.
*   ¿Nuevos Endpoints (URLs)? -> Crear en `web-api/.../web`.

## 4.3. Cuándo recompilar o reconstruir
*   **`mvn clean install`:** Ejecutar en la raíz siempre que añadas una clase nueva en `domain` o `infrastructure` y el `web-api` empiece a dar errores de "cannot find symbol".
*   **Rebuild DevContainer:** Hacer clic en "Rebuild Container" solo si modificas el archivo `.devcontainer/devcontainer.json` (ej. para añadir una nueva extensión de VSCode o una librería del sistema operativo base).

## 4.4. Control de Versiones (GIT)
El flujo se maneja desde la pestaña de control de código de VSCode (GitLens):
*   Asegurarse de que el `.gitignore` en la raíz contiene: `target/`, `.vscode-server/`, `*.log`.
*   **Commit:** Hacer commits pequeños por funcionalidad (ej. "feat: CRUD de Usuarios").

## 4.5. Generación para Producción (WebLogic)
Para generar el archivo desplegable que irá al servidor BEA Weblogic 14:
1. Cambiar el empaquetado en `web-api/pom.xml` de `<packaging>jar</packaging>` a `<packaging>war</packaging>`.
2. Excluir el Tomcat embebido en el mismo POM:
   ```xml
   <dependency>
       <groupId>org.springframework.boot</groupId>
       <artifactId>spring-boot-starter-tomcat</artifactId>
       <scope>provided</scope>
   </dependency>
3. Ejecutar desde la raíz: mvn clean package.
4. El archivo final se generará en web-api/target/web-api-1.0.0.war, listo para desplegar en el panel de administración de WebLogic.