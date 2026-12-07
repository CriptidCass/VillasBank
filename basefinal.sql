CREATE DATABASE  IF NOT EXISTS `proyectofinalbancario` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `proyectofinalbancario`;
-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: proyectofinalbancario
-- ------------------------------------------------------
-- Server version	8.0.46

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `codigos`
--

DROP TABLE IF EXISTS `codigos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `codigos` (
  `Id_Codigo` int NOT NULL AUTO_INCREMENT,
  `codigo` varchar(15) NOT NULL,
  `expiracion` datetime NOT NULL,
  `utilizado` tinyint(1) NOT NULL DEFAULT '0',
  PRIMARY KEY (`Id_Codigo`),
  UNIQUE KEY `codigo` (`codigo`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `codigos`
--

LOCK TABLES `codigos` WRITE;
/*!40000 ALTER TABLE `codigos` DISABLE KEYS */;
INSERT INTO `codigos` VALUES (1,'ADMIN123','2026-12-31 23:59:59',0);
/*!40000 ALTER TABLE `codigos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cuentas`
--

DROP TABLE IF EXISTS `cuentas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cuentas` (
  `Id_Cuenta` int NOT NULL AUTO_INCREMENT,
  `Id_Usuario` int NOT NULL,
  `Numero_cuenta` varchar(30) NOT NULL,
  `Saldo` decimal(10,2) NOT NULL,
  PRIMARY KEY (`Id_Cuenta`),
  UNIQUE KEY `Id_Usuario` (`Id_Usuario`),
  UNIQUE KEY `Numero_cuenta` (`Numero_cuenta`),
  CONSTRAINT `cuentas_ibfk_1` FOREIGN KEY (`Id_Usuario`) REFERENCES `usuarios` (`Id_Usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cuentas`
--

LOCK TABLES `cuentas` WRITE;
/*!40000 ALTER TABLE `cuentas` DISABLE KEYS */;
INSERT INTO `cuentas` VALUES (1,1,'02520',700.00),(2,2,'12345',1100.00);
/*!40000 ALTER TABLE `cuentas` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `depositos`
--

DROP TABLE IF EXISTS `depositos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `depositos` (
  `Id_Depositos` int NOT NULL AUTO_INCREMENT,
  `Id_Cuenta` int NOT NULL,
  `depositos` decimal(10,2) NOT NULL,
  `fecha_depositos` datetime NOT NULL,
  PRIMARY KEY (`Id_Depositos`),
  KEY `Id_Cuenta` (`Id_Cuenta`),
  CONSTRAINT `depositos_ibfk_1` FOREIGN KEY (`Id_Cuenta`) REFERENCES `cuentas` (`Id_Cuenta`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `depositos`
--

LOCK TABLES `depositos` WRITE;
/*!40000 ALTER TABLE `depositos` DISABLE KEYS */;
INSERT INTO `depositos` VALUES (1,1,1000.00,'2026-11-26 14:47:35'),(2,2,500.00,'2026-11-26 14:48:59');
/*!40000 ALTER TABLE `depositos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `transferencias`
--

DROP TABLE IF EXISTS `transferencias`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `transferencias` (
  `Id_Transferencias` int NOT NULL AUTO_INCREMENT,
  `cuenta_origen` int NOT NULL,
  `cuenta_destino` int NOT NULL,
  `cantidad` decimal(10,2) NOT NULL,
  `fecha_transferencia` datetime NOT NULL,
  PRIMARY KEY (`Id_Transferencias`),
  KEY `cuenta_origen` (`cuenta_origen`),
  KEY `cuenta_destino` (`cuenta_destino`),
  CONSTRAINT `transferencias_ibfk_1` FOREIGN KEY (`cuenta_origen`) REFERENCES `cuentas` (`Id_Cuenta`),
  CONSTRAINT `transferencias_ibfk_2` FOREIGN KEY (`cuenta_destino`) REFERENCES `cuentas` (`Id_Cuenta`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `transferencias`
--

LOCK TABLES `transferencias` WRITE;
/*!40000 ALTER TABLE `transferencias` DISABLE KEYS */;
INSERT INTO `transferencias` VALUES (1,1,2,300.00,'2026-11-26 14:53:00');
/*!40000 ALTER TABLE `transferencias` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuarios`
--

DROP TABLE IF EXISTS `usuarios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuarios` (
  `Id_Usuario` int NOT NULL AUTO_INCREMENT,
  `usuario` varchar(30) NOT NULL,
  `nombre` varchar(30) NOT NULL,
  `apellido` varchar(30) NOT NULL,
  `contraseña` varchar(255) NOT NULL,
  `telefono` varchar(20) NOT NULL,
  `correo` varchar(30) DEFAULT NULL,
  `rol` enum('CLIENTE','ADMIN') NOT NULL,
  PRIMARY KEY (`Id_Usuario`),
  UNIQUE KEY `usuario` (`usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuarios`
--

LOCK TABLES `usuarios` WRITE;
/*!40000 ALTER TABLE `usuarios` DISABLE KEYS */;
INSERT INTO `usuarios` VALUES (1,'pepito01','Pepito','Martinez','123456','4497278605','pepito@com.com','CLIENTE'),(2,'baruc01','Baruc','Rinaldi','789101','4494003684','baruc@com.com','CLIENTE');
/*!40000 ALTER TABLE `usuarios` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-01 11:52:21

#--Por conveniencias modificamos la ñ por n en contraseña
# --Cambio en el nombre de la variable
ALTER TABLE usuarios CHANGE `contraseña` contrasena VARCHAR(255) NOT NULL;
ALTER TABLE usuarios MODIFY correo VARCHAR(100) NOT NULL;

INSERT INTO cuentas (Id_Usuario, Numero_cuenta, Saldo)
SELECT u.Id_Usuario, CONCAT('1000', LPAD(u.Id_Usuario, 6, '0')), 0
FROM usuarios u
LEFT JOIN cuentas c ON c.Id_Usuario = u.Id_Usuario
WHERE u.rol = 'CLIENTE' AND c.Id_Cuenta IS NULL;

#---Correcciones
ALTER TABLE codigos ADD COLUMN tipo ENUM('DEPOSITO','ADMIN') NOT NULL DEFAULT 'DEPOSITO';
UPDATE codigos SET tipo = 'ADMIN' WHERE codigo = 'ADMIN123';

