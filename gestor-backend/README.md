# Gestor Backend

## Descripción
Gestor Backend es una aplicación web para gestionar tareas colaborativas, construida con Java y Spring Boot. Permite a los usuarios crear, asignar y gestionar tareas, así como autenticar y autorizar usuarios mediante JWT.

## Funcionalidades
- **Gestión de Tareas**: Crear, visualizar, actualizar y eliminar tareas.
- **Asignación de Tareas**: Asignar tareas a otros usuarios y establecer fechas de vencimiento y estados (por hacer, en progreso, finalizada).
- **Autenticación de Usuarios**: Solo los usuarios autenticados pueden ver y modificar sus propias tareas o las que les asignan.
- **Roles de Usuario**: Soporte para roles de admin y user.
- **Persistencia de Datos**: Utiliza H2 o PostgreSQL para almacenar tareas y usuarios.
- **Documentación**: Generación de documentación de la API con Swagger.
- **Validaciones**: Implementación de validaciones con Bean Validation.
- **Manejo de Errores**: Manejo de errores global con @ControllerAdvice.

## Requisitos
- Java 11 o superior
- Maven
- Base de datos H2 o PostgreSQL

## Instalación
1. Clonar el repositorio:
   ```
   git clone <URL_DEL_REPOSITORIO>
   ```
2. Navegar al directorio del proyecto:
   ```
   cd gestor-backend
   ```
3. Compilar el proyecto:
   ```
   mvn clean install
   ```
4. Ejecutar la aplicación:
   ```
   mvn spring-boot:run
   ```

## Uso
- La API REST está disponible en `http://localhost:8080/api/tasks` para gestionar tareas y `http://localhost:8080/api/users` para gestionar usuarios.
- Para acceder a la consola H2, dirígete a `http://localhost:8080/h2-console`.

## Documentación de la API
La documentación de la API se genera automáticamente y está disponible en `http://localhost:8080/swagger-ui.html`.

## Contribuciones
Las contribuciones son bienvenidas. Por favor, abre un issue o envía un pull request para discutir cambios.
