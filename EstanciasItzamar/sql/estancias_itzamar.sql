CREATE DATABASE IF NOT EXISTS estancias_itzamar
CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE estancias_itzamar;

CREATE TABLE IF NOT EXISTS estancias (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(120) NOT NULL,
    ubicacion VARCHAR(150) NOT NULL,
    precio_noche DECIMAL(10, 2) NOT NULL,
    capacidad INT NOT NULL,
    disponible BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS reservas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    estancia_id INT NOT NULL,
    huesped_nombre VARCHAR(120) NOT NULL,
    noches INT NOT NULL,
    total DECIMAL(10, 2) NOT NULL,
    CONSTRAINT fk_reserva_estancia
        FOREIGN KEY (estancia_id) REFERENCES estancias(id)
        ON DELETE CASCADE
);

INSERT INTO estancias (nombre, ubicacion, precio_noche, capacidad, disponible) VALUES
('Loft Centro Itzamar', 'Cuernavaca, Morelos', 1250.00, 2, TRUE),
('Villa Jardín del Sol', 'Tepoztlán, Morelos', 2400.00, 6, TRUE),
('Estudio Mirador', 'Cuautla, Morelos', 950.00, 2, FALSE);
