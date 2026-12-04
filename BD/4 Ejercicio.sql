CREATE DATABASE IF NOT EXISTS recaudacion;

USE recaudacion;

CREATE TABLE IF NOT EXISTS Vehiculo (
    matricula VARCHAR(7) PRIMARY KEY,
    marcaModelo VARCHAR(50),
    impuesto INT NOT NULL DEFAULT 50,
    CHECK (impuesto >= 10)
);

CREATE TABLE IF NOT EXISTS Guardia (
    codigoG VARCHAR(5) PRIMARY KEY,
    codigojefe VARCHAR(5),
    nombre VARCHAR(50),
    FOREIGN KEY (codigojefe) REFERENCES Guardia(codigoG)
);

CREATE TABLE IF NOT EXISTS Multas (
    Nmulta INT AUTO_INCREMENT PRIMARY KEY,
    codigoG VARCHAR(5),
    matricula VARCHAR(7),
    fecha DATE,
    lugar VARCHAR(100),
    descripcion VARCHAR(100),
    importe DECIMAL(6,2),
    CHECK (importe BETWEEN 15.00 AND 600.00),
    pagada ENUM('si', 'no') NOT NULL,
    FOREIGN KEY (codigoG) REFERENCES Guardia(codigoG),
    FOREIGN KEY (matricula) REFERENCES Vehiculo(matricula)
);

ALTER TABLE Vehiculo
MODIFY impuesto INT NOT NULL DEFAULT 50;

ALTER TABLE Guardia
ADD comisaria ENUM('Bilbo', 'Getxo');

ALTER TABLE Multas
DROP FOREIGN KEY multas_ibfk_2;

ALTER TABLE Vehiculo
MODIFY matricula INT UNSIGNED NOT NULL;

ALTER TABLE Multas
MODIFY matricula INT UNSIGNED;

ALTER TABLE Multas
ADD CONSTRAINT multa_ibfk_3
FOREIGN KEY (matricula) REFERENCES Vehiculo(matricula);

ALTER TABLE Multas
MODIFY descripcion VARCHAR(100) NOT NULL;
