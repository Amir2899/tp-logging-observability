-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1
-- Généré le : mer. 03 déc. 2025 à 16:08
-- Version du serveur : 10.4.32-MariaDB
-- Version de PHP : 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `profiling_db`
--

-- --------------------------------------------------------

--
-- Structure de la table `product`
--

CREATE TABLE `product` (
  `id` int(11) NOT NULL,
  `expiration_date` date DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `price` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `product`
--

INSERT INTO `product` (`id`, `expiration_date`, `name`, `price`) VALUES
(1, '2027-12-01', 'Laptop Pro (Expensive)', 3000),
(2, '2026-12-01', 'Coffee Mug (Cheap)', 15),
(3, '2030-12-01', '4K Monitor (Expensive)', 45),
(4, '2026-12-01', 'Mouse Pad (Cheap)', 5.99),
(5, '2026-12-01', 'Ebook Reader', 10),
(6, '2027-12-01', 'Laptop Pro (Expensive)', 1999.99),
(7, '2026-12-01', 'Coffee Mug (Cheap)', 9.5),
(8, '2030-12-01', '4K Monitor (Expensive)', 450),
(9, '2026-12-01', 'Mouse Pad (Cheap)', 5.99),
(10, '2026-12-01', 'Ebook Reader', 150),
(11, '2026-01-01', 'i phone 16 pro max', 900),
(13, '2026-06-01', 'clé usb', 25),
(14, '2027-12-01', 'Laptop Pro (Expensive)', 1999.99),
(15, '2026-12-01', 'Coffee Mug (Cheap)', 9.5),
(16, '2030-12-01', '4K Monitor (Expensive)', 450),
(17, '2026-12-01', 'Mouse Pad (Cheap)', 5.99),
(18, '2026-12-01', 'Ebook Reader', 150),
(20, '2026-06-01', 'B', 10),
(21, '2027-12-01', 'Laptop Pro (Expensive)', 1999.99),
(22, '2026-12-01', 'Coffee Mug (Cheap)', 9.5),
(23, '2030-12-01', '4K Monitor (Expensive)', 450),
(24, '2026-12-01', 'Mouse Pad (Cheap)', 5.99),
(25, '2026-12-01', 'Ebook Reader', 150),
(28, '2027-12-01', 'Laptop Pro (Expensive)', 1999.99),
(29, '2026-12-01', 'Coffee Mug (Cheap)', 9.5),
(30, '2030-12-01', '4K Monitor (Expensive)', 450),
(31, '2026-12-01', 'Mouse Pad (Cheap)', 5.99),
(32, '2026-12-01', 'Ebook Reader', 150),
(33, '2027-12-01', 'Laptop Pro (Expensive)', 1999.99),
(34, '2026-12-01', 'Coffee Mug (Cheap)', 9.5),
(35, '2030-12-01', '4K Monitor (Expensive)', 450),
(36, '2026-12-01', 'Mouse Pad (Cheap)', 5.99),
(37, '2026-12-01', 'Ebook Reader', 150),
(38, '2027-12-01', 'Laptop Pro (Expensive)', 1999.99),
(39, '2026-12-01', 'Coffee Mug (Cheap)', 9.5),
(40, '2030-12-01', '4K Monitor (Expensive)', 450),
(41, '2026-12-01', 'Mouse Pad (Cheap)', 5.99),
(42, '2026-12-01', 'Ebook Reader', 150),
(43, '2027-12-01', 'Laptop Pro (Expensive)', 1999.99),
(44, '2026-12-01', 'Coffee Mug (Cheap)', 9.5),
(45, '2030-12-01', '4K Monitor (Expensive)', 450),
(46, '2026-12-01', 'Mouse Pad (Cheap)', 5.99),
(47, '2026-12-01', 'Ebook Reader', 150),
(99, '2026-01-01', 'A', 12),
(100, '2017-05-05', 'samsung a5', 100);

-- --------------------------------------------------------

--
-- Structure de la table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `age` int(11) NOT NULL,
  `email` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `users`
--

INSERT INTO `users` (`id`, `age`, `email`, `name`, `password`) VALUES
(1, 25, 'alice@tp.com', 'Alice_Reader', 'pass'),
(2, 35, 'bob@tp.com', 'Bob_Writer', 'pass'),
(3, 45, 'charlie@tp.com', 'Charlie_Expensive', 'pass'),
(4, 25, 'alice@tp.com', 'Alice_Reader', 'pass'),
(5, 35, 'bob@tp.com', 'Bob_Writer', 'pass'),
(6, 45, 'charlie@tp.com', 'Charlie_Expensive', 'pass'),
(7, 25, 'alice@tp.com', 'Alice_Reader', 'pass'),
(8, 35, 'bob@tp.com', 'Bob_Writer', 'pass'),
(9, 45, 'charlie@tp.com', 'Charlie_Expensive', 'pass'),
(10, 25, 'alice@tp.com', 'Alice_Reader', 'pass'),
(11, 35, 'bob@tp.com', 'Bob_Writer', 'pass'),
(12, 45, 'charlie@tp.com', 'Charlie_Expensive', 'pass'),
(13, 25, 'alice@tp.com', 'Alice_Reader', 'pass'),
(14, 35, 'bob@tp.com', 'Bob_Writer', 'pass'),
(15, 45, 'charlie@tp.com', 'Charlie_Expensive', 'pass'),
(16, 25, 'alice@tp.com', 'Alice_Reader', 'pass'),
(17, 35, 'bob@tp.com', 'Bob_Writer', 'pass'),
(18, 45, 'charlie@tp.com', 'Charlie_Expensive', 'pass'),
(19, 25, 'alice@tp.com', 'Alice_Reader', 'pass'),
(20, 35, 'bob@tp.com', 'Bob_Writer', 'pass'),
(21, 45, 'charlie@tp.com', 'Charlie_Expensive', 'pass'),
(22, 25, 'alice@tp.com', 'Alice_Reader', 'pass'),
(23, 35, 'bob@tp.com', 'Bob_Writer', 'pass'),
(24, 45, 'charlie@tp.com', 'Charlie_Expensive', 'pass');

--
-- Index pour les tables déchargées
--

--
-- Index pour la table `product`
--
ALTER TABLE `product`
  ADD PRIMARY KEY (`id`);

--
-- Index pour la table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
