
CREATE DATABASE gestion_emergencias
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE gestion_emergencias;

-- 1. TABLA USUARIO
CREATE TABLE usuario (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nombre_usuario VARCHAR(50) NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL,
    nombre_completo VARCHAR(100) NOT NULL,
    rol VARCHAR(30) NOT NULL,
    estado BOOLEAN DEFAULT TRUE
);

-- 2. TABLA INCENDIO
CREATE TABLE incendio (
    id_incendio INT AUTO_INCREMENT PRIMARY KEY,
    ubicacion VARCHAR(200) NOT NULL,
    fecha_inicio DATETIME NOT NULL,
    fecha_termino DATETIME NULL,
    descripcion TEXT,
    nivel_gravedad VARCHAR(30) NOT NULL,
    estado VARCHAR(30) NOT NULL,
    id_usuario INT,

    FOREIGN KEY (id_usuario)
        REFERENCES usuario(id_usuario)
);

-- 3. TABLA VOLUNTARIO
CREATE TABLE voluntario (
    id_voluntario INT AUTO_INCREMENT PRIMARY KEY,
    rut VARCHAR(12) NOT NULL UNIQUE,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    telefono VARCHAR(20),
    correo VARCHAR(100),
    direccion VARCHAR(200),
    disponibilidad BOOLEAN DEFAULT TRUE,
    especialidad VARCHAR(100)
);

-- 4. TABLA PARTICIPACION
CREATE TABLE participacion (
    id_participacion INT AUTO_INCREMENT PRIMARY KEY,
    id_incendio INT NOT NULL,
    id_voluntario INT NOT NULL,
    fecha_asignacion DATETIME NOT NULL,
    fecha_retiro DATETIME NULL,
    funcion VARCHAR(100),
    estado VARCHAR(30) NOT NULL,

    FOREIGN KEY (id_incendio)
        REFERENCES incendio(id_incendio),

    FOREIGN KEY (id_voluntario)
        REFERENCES voluntario(id_voluntario),

    UNIQUE (id_incendio, id_voluntario)
);
