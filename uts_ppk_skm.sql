-- phpMyAdmin SQL Dump
-- version 5.2.2
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Oct 25, 2025 at 10:25 AM
-- Server version: 8.4.3
-- PHP Version: 8.3.16

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `uts_ppk_skm`
--
CREATE DATABASE IF NOT EXISTS `uts_ppk_skm` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE `uts_ppk_skm`;

-- --------------------------------------------------------

--
-- Table structure for table `kemahasiswaan`
--

CREATE TABLE `kemahasiswaan` (
  `id` bigint NOT NULL,
  `user_id` bigint DEFAULT NULL,
  `nama` varchar(255) DEFAULT NULL,
  `nip` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `kemahasiswaan`
--

INSERT INTO `kemahasiswaan` (`id`, `user_id`, `nama`, `nip`) VALUES
(3, 12, 'pak budi', '222333111');

-- --------------------------------------------------------

--
-- Table structure for table `mahasiswa`
--

CREATE TABLE `mahasiswa` (
  `id` bigint NOT NULL,
  `user_id` bigint DEFAULT NULL,
  `kelas` varchar(255) DEFAULT NULL,
  `nama` varchar(255) DEFAULT NULL,
  `nim` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `mahasiswa`
--

INSERT INTO `mahasiswa` (`id`, `user_id`, `kelas`, `nama`, `nim`) VALUES
(6, 10, '3SI1', 'Zaki', '222313244'),
(9, 14, NULL, 'rahmat', NULL),
(10, 15, NULL, 'rahmat', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `pengajuan`
--

CREATE TABLE `pengajuan` (
  `id` bigint NOT NULL,
  `file_pendukung` varchar(255) DEFAULT NULL,
  `tanggal_pengajuan` varchar(255) DEFAULT NULL,
  `tujuan_surat` varchar(255) DEFAULT NULL,
  `status` enum('DIAJUKAN','DITOLAK','DITERIMA') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `kemahasiswaan_id` bigint DEFAULT NULL,
  `mahasiswa_id` bigint DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `pengajuan`
--

INSERT INTO `pengajuan` (`id`, `file_pendukung`, `tanggal_pengajuan`, `tujuan_surat`, `status`, `kemahasiswaan_id`, `mahasiswa_id`) VALUES
(7, 'lampiran bukti file.pdf', '2025-10-25', 'perpanjang BPJS ', 'DITERIMA', 3, 6),
(9, NULL, '2025-10-25', 'lomba ', 'DIAJUKAN', NULL, 10),
(10, 'lampiran bukti file.pdf', '2025-10-25', 'tunjangan orang tua', 'DITOLAK', 3, 6);

-- --------------------------------------------------------

--
-- Table structure for table `surat`
--

CREATE TABLE `surat` (
  `id` bigint NOT NULL,
  `pengajuan_id` bigint DEFAULT NULL,
  `tanggal_terbit` datetime(6) DEFAULT NULL,
  `file` varchar(255) DEFAULT NULL,
  `nomor_surat` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `surat`
--

INSERT INTO `surat` (`id`, `pengajuan_id`, `tanggal_terbit`, `file`, `nomor_surat`) VALUES
(3, 7, '2025-10-25 14:28:39.336000', 'SKM_ZAKI_7.pdf', '007/SKMA/X/2025');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` bigint NOT NULL,
  `email` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `role` enum('ADMIN','KEMAHASISWAAN','MAHASISWA') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `email`, `password`, `role`) VALUES
(1, 'admin@stis.ac.id', '$2a$10$1735/a5oiHNljMYv.o6TcOTQXqwXAkmj8Z7Ptbyy45emDfyGLZQ2W', 'ADMIN'),
(10, '222313244@stis.ac.id', '$2a$10$TqaypduvBJ6M6AkhHbau9.cEll.KDyC.eUNf1x/E3upOyaPcfq4.y', 'MAHASISWA'),
(12, 'kemahasiswaan@stis.ac.id', '$2a$10$rmK4g3DDhYZQG4814z9isuJnxRC7yKwWbSpGN6q0Mz5b7QyiBmHE2', 'KEMAHASISWAAN'),
(14, '222313111', '$2a$10$mJvL.sZLaLjbqSxIARZ8r.pQtw7WT3zaL6L/ivxBZuXBD45F4i0Yy', 'MAHASISWA'),
(15, '222313111@stis.ac.id', '$2a$10$hRAhTJSCEVtSfmFG3K2dTe1k6e2bo5QVIhQkQ1DgEkTzaJ1DUsHyS', 'MAHASISWA');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `kemahasiswaan`
--
ALTER TABLE `kemahasiswaan`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKk898rv9c77jntl3w2x0jw89n9` (`user_id`);

--
-- Indexes for table `mahasiswa`
--
ALTER TABLE `mahasiswa`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UK3yi20ac10qec2vk087onmk4hs` (`user_id`);

--
-- Indexes for table `pengajuan`
--
ALTER TABLE `pengajuan`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKjiy3evbfqqrhl899le42pc3o4` (`kemahasiswaan_id`),
  ADD KEY `FK8drgb3dr676ft0tvfp6jb80nm` (`mahasiswa_id`);

--
-- Indexes for table `surat`
--
ALTER TABLE `surat`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKt7yjk67miw58uedr4v67pmmyw` (`pengajuan_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `kemahasiswaan`
--
ALTER TABLE `kemahasiswaan`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `mahasiswa`
--
ALTER TABLE `mahasiswa`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `pengajuan`
--
ALTER TABLE `pengajuan`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `surat`
--
ALTER TABLE `surat`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` bigint NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `kemahasiswaan`
--
ALTER TABLE `kemahasiswaan`
  ADD CONSTRAINT `FKfkt5h4ypdji6094fkh33b31c6` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `mahasiswa`
--
ALTER TABLE `mahasiswa`
  ADD CONSTRAINT `FK5pqlohrl6plp7qhiug2a8hayg` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `pengajuan`
--
ALTER TABLE `pengajuan`
  ADD CONSTRAINT `FK8drgb3dr676ft0tvfp6jb80nm` FOREIGN KEY (`mahasiswa_id`) REFERENCES `mahasiswa` (`id`),
  ADD CONSTRAINT `FKjiy3evbfqqrhl899le42pc3o4` FOREIGN KEY (`kemahasiswaan_id`) REFERENCES `kemahasiswaan` (`id`);

--
-- Constraints for table `surat`
--
ALTER TABLE `surat`
  ADD CONSTRAINT `FK1yd90nb075oxgqp11aggs8hk1` FOREIGN KEY (`pengajuan_id`) REFERENCES `pengajuan` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
