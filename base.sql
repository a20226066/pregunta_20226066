CREATE DATABASE IF NOT EXISTS `gameshop4` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `gameshop4`;

-- 1. Tabla generos
DROP TABLE IF EXISTS `juegos`;
DROP TABLE IF EXISTS `generos`;
CREATE TABLE `generos` (
  `idgenero` INT NOT NULL AUTO_INCREMENT,
  `nombre` VARCHAR(100) NOT NULL,
  `descripcion` VARCHAR(255) DEFAULT NULL,
  PRIMARY KEY (`idgenero`)
) ENGINE=InnoDB;

-- 2. Tabla plataformas
DROP TABLE IF EXISTS `plataformas`;
CREATE TABLE `plataformas` (
  `idplataforma` INT NOT NULL AUTO_INCREMENT,
  `nombre` VARCHAR(100) NOT NULL,
  `descripcion` VARCHAR(255) DEFAULT NULL,
  PRIMARY KEY (`idplataforma`)
) ENGINE=InnoDB;

-- 3. Tabla editoras
DROP TABLE IF EXISTS `editoras`;
CREATE TABLE `editoras` (
  `ideditora` INT NOT NULL AUTO_INCREMENT,
  `nombre` VARCHAR(100) NOT NULL,
  `descripcion` VARCHAR(255) DEFAULT NULL,
  PRIMARY KEY (`ideditora`)
) ENGINE=InnoDB;

-- 4. Tabla distribuidoras
DROP TABLE IF EXISTS `distribuidoras`;
CREATE TABLE `distribuidoras` (
  `iddistribuidora` INT NOT NULL AUTO_INCREMENT,
  `nombre` VARCHAR(100) NOT NULL,
  `descripcion` VARCHAR(255) DEFAULT NULL,
  PRIMARY KEY (`iddistribuidora`)
) ENGINE=InnoDB;

-- 5. Tabla principal juegos
CREATE TABLE `juegos` (
  `idjuego` INT NOT NULL AUTO_INCREMENT,
  `nombre` VARCHAR(150) NOT NULL,
  `descripcion` VARCHAR(500) DEFAULT NULL,
  `precio` DECIMAL(10,2) NOT NULL,
  `image` VARCHAR(255) DEFAULT NULL,
  `idgenero` INT NOT NULL,
  `idplataforma` INT NOT NULL,
  `ideditora` INT NOT NULL,
  `iddistribuidora` INT NOT NULL,
  PRIMARY KEY (`idjuego`),
  CONSTRAINT `fk_juegos_generos` FOREIGN KEY (`idgenero`) REFERENCES `generos` (`idgenero`),
  CONSTRAINT `fk_juegos_plataformas` FOREIGN KEY (`idplataforma`) REFERENCES `plataformas` (`idplataforma`),
  CONSTRAINT `fk_juegos_editoras` FOREIGN KEY (`ideditora`) REFERENCES `editoras` (`ideditora`),
  CONSTRAINT `fk_juegos_distribuidoras` FOREIGN KEY (`iddistribuidora`) REFERENCES `distribuidoras` (`iddistribuidora`)
) ENGINE=InnoDB;

-- Datos de prueba iniciales
INSERT INTO `generos` (`nombre`, `descripcion`) VALUES
('Acción', 'Juegos de combate rápido y reflejos'),
('Aventura', 'Juegos centrados en exploración e historia'),
('RPG', 'Juegos de rol y progresión de personajes');

INSERT INTO `plataformas` (`nombre`, `descripcion`) VALUES
('PlayStation 5', 'Consola de sobremesa de Sony'),
('PC', 'Computadora personal Windows/Linux'),
('Nintendo Switch', 'Consola híbrida de Nintendo');

INSERT INTO `editoras` (`nombre`, `descripcion`) VALUES
('Sony Interactive Entertainment', 'Editora oficial de PlayStation'),
('Square Enix', 'Desarrolladora y editora japonesa'),
('Nintendo', 'Empresa japonesa de videojuegos');

INSERT INTO `distribuidoras` (`nombre`, `descripcion`) VALUES
('PlayStation Store', 'Distribución digital oficial'),
('Steam', 'Plataforma digital para PC'),
('Nintendo eShop', 'Tienda digital de Nintendo');

INSERT INTO `juegos` (`nombre`, `descripcion`, `precio`, `image`, `idgenero`, `idplataforma`, `ideditora`, `iddistribuidora`) VALUES
('God of War Ragnarök', 'Aventura mitológica protagonizada por Kratos y Atreus', 249.90, 'gow_ragnarok.jpg', 1, 1, 1, 1),
('Final Fantasy XVI', 'Juego de rol y acción ambientado en Valisthea', 229.00, 'ffxvi.jpg', 3, 2, 2, 2);