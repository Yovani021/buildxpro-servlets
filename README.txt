Evidencia de producto: GA7-220501096-AA2-EV02

Descripción general

Este proyecto implementa el módulo de gestión de usuarios del sistema Build X Pro,
un software de apoyo a la administración de obras de construcción.
El módulo permite listar, registrar y eliminar usuarios, cumpliendo los requisitos de:

- Formularios web gestionados por servlets (controladores Spring Boot)
- Comunicación mediante métodos GET y POST
- Páginas dinámicas generadas desde el servidor (Thymeleaf, equivalente moderno a JSP)
- Persistencia de datos con MySQL y JDBC (JdbcTemplate)
- Ejecución en servidor embebido Tomcat

────────────────────────────────────────────

Requisitos previos

1. Java JDK 17 o superior.
2. Apache Maven instalado.
3. Servidor MySQL activo en el puerto 3306.
4. Editor recomendado: IntelliJ IDEA, Eclipse o VS Code con extensión Java.

────────────────────────────────────────────
Instalación y configuración

1. Clonar o copiar el proyecto en una carpeta local, por ejemplo:
   C:\Users\Asus\Documents\buildxpro-springboot

2. Crear la base de datos ejecutando el script db_init.sql:

   CREATE DATABASE IF NOT EXISTS buildxpro_db;
   USE buildxpro_db;

   CREATE TABLE usuarios (
     id_usuario INT AUTO_INCREMENT PRIMARY KEY,
     nombre VARCHAR(100),
     correo VARCHAR(150),
     usuario VARCHAR(50)
   );

   INSERT INTO usuarios (nombre, correo, usuario) VALUES
   ('Sebastián López','sebastian@buildxpro.com','sebastian'),
   ('Ximena Calderón','ximena@buildxpro.com','ximena');

3. Editar el archivo src/main/resources/application.properties:

   spring.datasource.url=jdbc:mysql://localhost:3306/buildxpro_db
   spring.datasource.username=root
   spring.datasource.password=TU_CONTRASEÑA

────────────────────────────────────────────
Compilación del proyecto

En la raíz del proyecto ejecutar:
   mvn clean package

Esto generará el archivo:
   target/buildxpro-springboot-1.0.0.jar

────────────────────────────────────────────
Ejecución del sistema

Ejecutar en consola:
   java -jar target/buildxpro-springboot-1.0.0.jar

Luego acceder en el navegador a:
   http://localhost:8080/usuarios

────────────────────────────────────────────
Funcionalidades principales

Acción               | Método | URL                            | Descripción
----------------------|---------|--------------------------------|------------------------------------
Listar usuarios       | GET     | /usuarios                     | Muestra todos los usuarios
Registrar usuario     | POST    | /usuarios/guardar              | Crea un nuevo usuario
Eliminar usuario      | GET     | /usuarios/eliminar/{id}        | Elimina un usuario

────────────────────────────────────────────
 Pruebas realizadas

✅ Conexión a MySQL estable
✅ Inserción y eliminación de usuarios
✅ Listado dinámico en tabla HTML
✅ Validación de entradas y manejo de errores

────────────────────────────────────────────
Estructura del proyecto

buildxpro-springboot/
├─ pom.xml
├─ db_init.sql
├─ src/
│  ├─ main/java/com/buildxpro/
│  │   ├─ BuildxproApplication.java
│  │   ├─ controller/UsuarioController.java
│  │   ├─ dao/UsuarioDAO.java
│  │   └─ model/Usuario.java
│  └─ main/resources/
│      ├─ application.properties
│      └─ templates/
│          ├─ usuarios-list.html
│          └─ usuarios-form.html

────────────────────────────────────────────
Cumplimiento de criterios

Criterio                                     | Cumplido
---------------------------------------------|----------
Codificación del módulo web con Java         | ✅
Uso de formularios HTML                      | ✅
Métodos GET y POST                           | ✅
Uso de JSP o equivalente (Thymeleaf)         | ✅
Integración con MySQL                        | ✅
Pruebas funcionales                          | ✅

────────────────────────────────────────────

