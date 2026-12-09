-- Crear la base de datos
CREATE DATABASE biblioteca_db;

-- Usar la base de datos
USE biblioteca_db;

-- Crear tabla principal (socios)
CREATE TABLE socios (
    id_socio INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    telefono VARCHAR(20)
);

-- Crear tabla relacionada (prestamos)
CREATE TABLE prestamos (
    id_prestamo INT AUTO_INCREMENT PRIMARY KEY,
    fecha_prestamo DATE NOT NULL,
    fecha_devolucion DATE,
    libro VARCHAR(150) NOT NULL,
    id_socio INT,
    FOREIGN KEY (id_socio) REFERENCES socios(id_socio)
);

-- Insertar registros en socios
INSERT INTO socios (nombre, email, telefono) VALUES
('Laura Sánchez', 'laura@example.com', '610123456'),
('Pedro Gómez', 'pedro@example.com', '610234567'),
('Marta Ruiz', 'marta@example.com', '610345678'),
('David Torres', 'david@example.com', '610456789'),
('Elena Navarro', 'elena@example.com', '610567890');

-- Insertar registros en prestamos
INSERT INTO prestamos (fecha_prestamo, fecha_devolucion, libro, id_socio) VALUES
('2026-02-01', '2026-02-15', 'El Quijote', 1),
('2026-02-03', NULL, 'La sombra del viento', 2),
('2026-02-05', '2026-02-20', 'Cien años de soledad', 1),
('2026-02-10', NULL, '1984', 3),
('2026-02-12', '2026-02-25', 'Don Juan Tenorio', 4);
