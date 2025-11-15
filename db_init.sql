-- Crear BD
CREATE DATABASE IF NOT EXISTS buildxpro_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE buildxpro_db;

-- Tabla usuarios
CREATE TABLE IF NOT EXISTS usuarios (
  id_usuario INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL,
  correo VARCHAR(150),
  usuario VARCHAR(50) UNIQUE NOT NULL
);

-- Datos de ejemplo
INSERT IGNORE INTO usuarios (nombre, correo, usuario) VALUES
('Sebastián López','sebastian@buildxpro.com','sebastian'),
('Ximena Calderón','ximena@buildxpro.com','ximena');
show tables