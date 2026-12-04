CREATE DATABASE gestion_emergencia
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE gestion_emergencia;

-- =========================================
-- TABLA PRINCIPAL: USUARIOS
-- =========================================

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    rut VARCHAR(12) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    telefono VARCHAR(20) NOT NULL,
    rol ENUM('ADMIN', 'VOLUNTARIO') NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE
);

-- =========================================
-- TABLA: VOLUNTARIOS
-- =========================================

CREATE TABLE voluntarios (
    id_usuario INT PRIMARY KEY,
    fecha_ingreso DATE NOT NULL,
    disponibilidad BOOLEAN NOT NULL DEFAULT TRUE,
    descripcion TEXT,

    CONSTRAINT fk_voluntario_usuario
        FOREIGN KEY (id_usuario)
        REFERENCES usuarios(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

-- =========================================
-- TABLA: ADMINISTRADORES
-- =========================================

CREATE TABLE administradores (
    id_usuario INT PRIMARY KEY,
    cargo VARCHAR(100) NOT NULL,

    CONSTRAINT fk_admin_usuario
        FOREIGN KEY (id_usuario)
        REFERENCES usuarios(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);