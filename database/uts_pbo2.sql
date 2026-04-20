-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Apr 17, 2026 at 03:26 PM
-- Server version: 10.4.32-MariaDB-log
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `uts_pbo2`
--

-- --------------------------------------------------------

--
-- Table structure for table `dosen`
--

CREATE TABLE `dosen` (
  `kode_dosen` varchar(10) NOT NULL,
  `nama_dosen` varchar(100) NOT NULL,
  `keahlian` varchar(100) NOT NULL,
  `alamat` varchar(180) NOT NULL DEFAULT '-',
  `jabatan` enum('DOSEN','DOSEN_WALI','KAPRODI') NOT NULL DEFAULT 'DOSEN',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `dosen`
--

INSERT INTO `dosen` (`kode_dosen`, `nama_dosen`, `keahlian`, `alamat`, `jabatan`, `created_at`) VALUES
('DSN001', 'Iwan Ridwan', 'Pemrograman Berorientasi Objek', 'Jl. Asia Afrika No. 12 Bandung', 'DOSEN', '2026-04-16 17:33:22'),
('DSN002', 'Rina Lestari', 'Basis Data', 'Jl. Cibaduyut Raya No. 45 Bandung', 'DOSEN', '2026-04-16 17:33:22'),
('DSN003', 'Agus Pratama', 'Algoritma', 'Jl. Buah Batu No. 21 Bandung', 'DOSEN', '2026-04-16 17:33:22'),
('DSN004', 'Siti Nurhaliza', 'Jaringan Komputer', 'Jl. Dipatiukur No. 88 Bandung', 'DOSEN', '2026-04-16 17:33:22'),
('DSN005', 'Dedi Setiawan', 'Sistem Operasi', 'Jl. Soekarno Hatta No. 101 Bandung', 'DOSEN', '2026-04-16 17:33:22'),
('DSN006', 'Maya Kartika', 'Rekayasa Perangkat Lunak', 'Jl. Antapani Lama No. 7 Bandung', 'DOSEN', '2026-04-16 17:33:22'),
('DSN007', 'Budi Santoso', 'Matematika Komputasi', 'Jl. Gegerkalong Hilir No. 16 Bandung', 'DOSEN', '2026-04-16 17:33:22'),
('DSN008', 'Nadia Faradila', 'Kecerdasan Buatan', 'Jl. Cikutra Barat No. 31 Bandung', 'DOSEN', '2026-04-16 17:33:22'),
('DSN009', 'Rizky Ramadhan', 'Keamanan Informasi', 'Jl. Setiabudi No. 9 Bandung', 'DOSEN', '2026-04-16 17:33:22'),
('DSN010', 'Fitri Amalia', 'Interaksi Manusia Komputer', 'Jl. Pasteur No. 14 Bandung', 'DOSEN', '2026-04-16 17:33:22'),
('DSN011', 'Hendra Wijaya', 'Mobile Programming', 'Jl. Kebon Jati No. 6 Bandung', 'DOSEN', '2026-04-16 17:33:22'),
('DSN012', 'Lukman Hakim', 'Cloud Computing', 'Jl. Sudirman No. 19 Bandung', 'DOSEN', '2026-04-16 17:33:22'),
('DSN013', 'Aulia Rahman', 'Data Mining', 'Jl. Merdeka No. 5 Bandung', 'KAPRODI', '2026-04-16 17:33:22'),
('DSN014', 'Putri Maharani', 'Manajemen Proyek TI', 'Jl. Dago No. 11 Bandung', 'KAPRODI', '2026-04-16 17:33:22'),
('DSN015', 'Fajar Nugroho', 'Statistika', 'Jl. Pahlawan No. 3 Bandung', 'KAPRODI', '2026-04-16 17:33:22'),
('DSN016', 'Citra Permata', 'Etika Profesi', 'Jl. Braga No. 8 Bandung', 'KAPRODI', '2026-04-16 17:33:22');

-- --------------------------------------------------------

--
-- Table structure for table `dosen_pengampu`
--

CREATE TABLE `dosen_pengampu` (
  `id` int(11) NOT NULL,
  `kode_dosen` varchar(10) NOT NULL,
  `kode_mk` varchar(16) NOT NULL,
  `tahun_akademik` varchar(9) NOT NULL,
  `kelas` varchar(10) DEFAULT NULL COMMENT 'Kelas paralel (A, B, C, dst)',
  `bobot_absensi` decimal(5,2) NOT NULL DEFAULT 15.00,
  `bobot_tugas` decimal(5,2) NOT NULL DEFAULT 20.00,
  `bobot_kuis` decimal(5,2) NOT NULL DEFAULT 15.00,
  `bobot_uts` decimal(5,2) NOT NULL DEFAULT 25.00,
  `bobot_uas` decimal(5,2) NOT NULL DEFAULT 25.00,
  `created_by` int(11) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ;

--
-- Dumping data for table `dosen_pengampu`
--

INSERT INTO `dosen_pengampu` (`id`, `kode_dosen`, `kode_mk`, `tahun_akademik`, `kelas`, `bobot_absensi`, `bobot_tugas`, `bobot_kuis`, `bobot_uts`, `bobot_uas`, `created_by`, `created_at`, `updated_at`) VALUES
(1, 'DSN004', 'MK103', '2025/2026', 'A', 10.00, 25.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(2, 'DSN005', 'MK103', '2025/2026', 'B', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(3, 'DSN008', 'MK107', '2025/2026', 'A', 10.00, 25.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(4, 'DSN009', 'MK107', '2025/2026', 'B', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(5, 'DSN012', 'MK203', '2025/2026', 'A', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(6, 'DSN013', 'MK203', '2025/2026', 'B', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(7, 'DSN016', 'MK207', '2025/2026', 'A', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(8, 'DSN001', 'MK207', '2025/2026', 'B', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(9, 'DSN005', 'MK104', '2025/2026', 'A', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(10, 'DSN006', 'MK104', '2025/2026', 'B', 20.00, 20.00, 10.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(11, 'DSN009', 'MK108', '2025/2026', 'A', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(12, 'DSN010', 'MK108', '2025/2026', 'B', 20.00, 20.00, 10.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(13, 'DSN013', 'MK204', '2025/2026', 'A', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(14, 'DSN014', 'MK204', '2025/2026', 'B', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(15, 'DSN001', 'MK208', '2025/2026', 'A', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(16, 'DSN002', 'MK208', '2025/2026', 'B', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(17, 'DSN003', 'MK102', '2025/2026', 'A', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(18, 'DSN004', 'MK102', '2025/2026', 'B', 20.00, 20.00, 10.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(19, 'DSN007', 'MK106', '2025/2026', 'A', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(20, 'DSN008', 'MK106', '2025/2026', 'B', 20.00, 20.00, 10.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(21, 'DSN011', 'MK202', '2025/2026', 'A', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(22, 'DSN012', 'MK202', '2025/2026', 'B', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(23, 'DSN015', 'MK206', '2025/2026', 'A', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(24, 'DSN016', 'MK206', '2025/2026', 'B', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(25, 'DSN002', 'MK101', '2025/2026', 'A', 10.00, 25.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(26, 'DSN003', 'MK101', '2025/2026', 'B', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(27, 'DSN006', 'MK105', '2025/2026', 'A', 10.00, 25.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(28, 'DSN007', 'MK105', '2025/2026', 'B', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(29, 'DSN010', 'MK201', '2025/2026', 'A', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(30, 'DSN011', 'MK201', '2025/2026', 'B', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(31, 'DSN014', 'MK205', '2025/2026', 'A', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(32, 'DSN015', 'MK205', '2025/2026', 'B', 15.00, 20.00, 15.00, 25.00, 25.00, 1, '2026-04-16 17:33:22', '2026-04-16 17:33:22');

-- --------------------------------------------------------

--
-- Table structure for table `krs`
--

CREATE TABLE `krs` (
  `id` int(11) NOT NULL,
  `nim` char(5) NOT NULL,
  `kode_mk` varchar(16) NOT NULL,
  `pengampu_id` int(11) NOT NULL COMMENT 'Referensi ke dosen_pengampu',
  `semester` tinyint(4) NOT NULL,
  `tahun_akademik` varchar(9) NOT NULL,
  `is_mengulang` tinyint(1) NOT NULL DEFAULT 0,
  `ukt_lunas` tinyint(1) NOT NULL DEFAULT 0,
  `acc_dosen_wali` tinyint(1) NOT NULL DEFAULT 0,
  `acc_dosen_prodi` tinyint(1) NOT NULL DEFAULT 0,
  `acc_at` timestamp NULL DEFAULT NULL,
  `created_by` int(11) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ;

--
-- Dumping data for table `krs`
--

INSERT INTO `krs` (`id`, `nim`, `kode_mk`, `pengampu_id`, `semester`, `tahun_akademik`, `is_mengulang`, `ukt_lunas`, `acc_dosen_wali`, `acc_dosen_prodi`, `acc_at`, `created_by`, `created_at`) VALUES
(1, '23003', 'MK103', 2, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(2, '23003', 'MK107', 4, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(3, '23007', 'MK103', 2, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(4, '23007', 'MK107', 4, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(5, '23011', 'MK103', 2, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(6, '23011', 'MK107', 4, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(7, '23015', 'MK103', 2, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(8, '23015', 'MK107', 4, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(9, '23019', 'MK103', 2, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(10, '23019', 'MK107', 4, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(11, '23023', 'MK103', 2, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(12, '23023', 'MK107', 4, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(13, '23004', 'MK104', 9, 1, '2025/2026', 0, 0, 0, 0, NULL, 2, '2026-04-16 17:33:22'),
(14, '23004', 'MK108', 11, 1, '2025/2026', 0, 0, 0, 0, NULL, 2, '2026-04-16 17:33:22'),
(15, '23008', 'MK104', 9, 1, '2025/2026', 0, 0, 0, 0, NULL, 2, '2026-04-16 17:33:22'),
(16, '23008', 'MK108', 11, 1, '2025/2026', 0, 0, 0, 0, NULL, 2, '2026-04-16 17:33:22'),
(17, '23012', 'MK104', 9, 1, '2025/2026', 0, 0, 0, 0, NULL, 2, '2026-04-16 17:33:22'),
(18, '23012', 'MK108', 11, 1, '2025/2026', 0, 0, 0, 0, NULL, 2, '2026-04-16 17:33:22'),
(19, '23016', 'MK104', 9, 1, '2025/2026', 0, 0, 0, 0, NULL, 2, '2026-04-16 17:33:22'),
(20, '23016', 'MK108', 11, 1, '2025/2026', 0, 0, 0, 0, NULL, 2, '2026-04-16 17:33:22'),
(21, '23020', 'MK104', 9, 1, '2025/2026', 0, 0, 0, 0, NULL, 2, '2026-04-16 17:33:22'),
(22, '23020', 'MK108', 11, 1, '2025/2026', 0, 0, 0, 0, NULL, 2, '2026-04-16 17:33:22'),
(23, '23024', 'MK104', 9, 1, '2025/2026', 0, 0, 0, 0, NULL, 2, '2026-04-16 17:33:22'),
(24, '23024', 'MK108', 11, 1, '2025/2026', 0, 0, 0, 0, NULL, 2, '2026-04-16 17:33:22'),
(25, '23002', 'MK102', 17, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(26, '23002', 'MK106', 19, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(27, '23006', 'MK102', 17, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(28, '23006', 'MK106', 19, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(29, '23010', 'MK102', 17, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(30, '23010', 'MK106', 19, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(31, '23014', 'MK102', 17, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(32, '23014', 'MK106', 19, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(33, '23018', 'MK102', 17, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(34, '23018', 'MK106', 19, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(35, '23022', 'MK102', 17, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(36, '23022', 'MK106', 19, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(37, '23001', 'MK101', 26, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(38, '23001', 'MK105', 28, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(39, '23005', 'MK101', 26, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(40, '23005', 'MK105', 28, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(41, '23009', 'MK101', 26, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(42, '23009', 'MK105', 28, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(43, '23013', 'MK101', 26, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(44, '23013', 'MK105', 28, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(45, '23017', 'MK101', 26, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(46, '23017', 'MK105', 28, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(47, '23021', 'MK101', 26, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22'),
(48, '23021', 'MK105', 28, 1, '2025/2026', 0, 1, 1, 0, '2026-04-16 17:33:22', 2, '2026-04-16 17:33:22');

-- --------------------------------------------------------

--
-- Table structure for table `mahasiswa`
--

CREATE TABLE `mahasiswa` (
  `nim` char(5) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `jenis_kelamin` enum('Laki-laki','Perempuan') NOT NULL DEFAULT 'Laki-laki',
  `alamat` varchar(180) NOT NULL DEFAULT '-',
  `prodi` varchar(80) NOT NULL DEFAULT 'Teknik Informatika',
  `kode_prodi` varchar(10) NOT NULL DEFAULT 'TIF',
  `kode_kelas` varchar(24) NOT NULL DEFAULT 'TIF 25A CID',
  `kode_dosen_wali` varchar(10) NOT NULL DEFAULT 'DSN001',
  `angkatan` year(4) NOT NULL,
  `status` enum('AKTIF','NONAKTIF') NOT NULL DEFAULT 'AKTIF',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ;

--
-- Dumping data for table `mahasiswa`
--

INSERT INTO `mahasiswa` (`nim`, `nama`, `jenis_kelamin`, `alamat`, `prodi`, `kode_prodi`, `kode_kelas`, `kode_dosen_wali`, `angkatan`, `status`, `created_at`) VALUES
('23001', 'Aditya Pratama', 'Laki-laki', 'Jl. Asia Afrika No. 12 Bandung', 'Teknik Informatika', 'TIF', 'TIF 25A CID', 'DSN001', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23002', 'Bella Safitri', 'Perempuan', 'Jl. Cibaduyut Raya No. 45 Bandung', 'Teknik Industri', 'TI', 'TI 21F', 'DSN002', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23003', 'Candra Wijaya', 'Laki-laki', 'Jl. Buah Batu No. 21 Bandung', 'DKV', 'DKV', 'DKV 24C', 'DSN003', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23004', 'Dewi Lestari', 'Perempuan', 'Jl. Dipatiukur No. 88 Bandung', 'Retail', 'RETAIL', 'RETAIL 24B', 'DSN004', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23005', 'Eka Saputra', 'Laki-laki', 'Jl. Soekarno Hatta No. 101 Bandung', 'Teknik Informatika', 'TIF', 'TIF 25A CNS', 'DSN005', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23006', 'Farhan Maulana', 'Perempuan', 'Jl. Antapani Lama No. 7 Bandung', 'Teknik Industri', 'TI', 'TI 22F', 'DSN006', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23007', 'Gita Amelia', 'Laki-laki', 'Jl. Gegerkalong Hilir No. 16 Bandung', 'DKV', 'DKV', 'DKV 23A', 'DSN007', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23008', 'Hafiz Ramadhan', 'Perempuan', 'Jl. Cikutra Barat No. 31 Bandung', 'Retail', 'RETAIL', 'RETAIL 25B', 'DSN008', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23009', 'Indah Puspita', 'Laki-laki', 'Jl. Asia Afrika No. 12 Bandung', 'Teknik Informatika', 'TIF', 'TIF 25A CID', 'DSN009', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23010', 'Joko Nugraha', 'Perempuan', 'Jl. Cibaduyut Raya No. 45 Bandung', 'Teknik Industri', 'TI', 'TI 21F', 'DSN010', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23011', 'Kartika Sari', 'Laki-laki', 'Jl. Buah Batu No. 21 Bandung', 'DKV', 'DKV', 'DKV 24B', 'DSN011', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23012', 'Laras Wulandari', 'Perempuan', 'Jl. Dipatiukur No. 88 Bandung', 'Retail', 'RETAIL', 'RETAIL 24B', 'DSN012', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23013', 'Muhammad Iqbal', 'Laki-laki', 'Jl. Soekarno Hatta No. 101 Bandung', 'Teknik Informatika', 'TIF', 'TIF 25A CNS', 'DSN001', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23014', 'Nabila Putri', 'Perempuan', 'Jl. Antapani Lama No. 7 Bandung', 'Teknik Industri', 'TI', 'TI 22F', 'DSN002', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23015', 'Oki Firmansyah', 'Laki-laki', 'Jl. Gegerkalong Hilir No. 16 Bandung', 'DKV', 'DKV', 'DKV 23C', 'DSN003', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23016', 'Pandu Herlambang', 'Perempuan', 'Jl. Cikutra Barat No. 31 Bandung', 'Retail', 'RETAIL', 'RETAIL 25B', 'DSN004', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23017', 'Qori Azizah', 'Laki-laki', 'Jl. Asia Afrika No. 12 Bandung', 'Teknik Informatika', 'TIF', 'TIF 25A CID', 'DSN005', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23018', 'Rafi Alfarizi', 'Perempuan', 'Jl. Cibaduyut Raya No. 45 Bandung', 'Teknik Industri', 'TI', 'TI 21F', 'DSN006', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23019', 'Salsa Maharani', 'Laki-laki', 'Jl. Buah Batu No. 21 Bandung', 'DKV', 'DKV', 'DKV 24A', 'DSN007', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23020', 'Tegar Pamungkas', 'Perempuan', 'Jl. Dipatiukur No. 88 Bandung', 'Retail', 'RETAIL', 'RETAIL 24B', 'DSN008', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23021', 'Ulfa Nuraini', 'Laki-laki', 'Jl. Soekarno Hatta No. 101 Bandung', 'Teknik Informatika', 'TIF', 'TIF 25A CNS', 'DSN009', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23022', 'Vina Apriliyani', 'Perempuan', 'Jl. Antapani Lama No. 7 Bandung', 'Teknik Industri', 'TI', 'TI 22F', 'DSN010', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23023', 'Wahyu Saputra', 'Laki-laki', 'Jl. Gegerkalong Hilir No. 16 Bandung', 'DKV', 'DKV', 'DKV 23B', 'DSN011', '2023', 'AKTIF', '2026-04-16 17:33:22'),
('23024', 'Yuni Kartika', 'Perempuan', 'Jl. Cikutra Barat No. 31 Bandung', 'Retail', 'RETAIL', 'RETAIL 25B', 'DSN012', '2023', 'AKTIF', '2026-04-16 17:33:22');

-- --------------------------------------------------------

--
-- Table structure for table `matakuliah`
--

CREATE TABLE `matakuliah` (
  `kode_mk` varchar(16) NOT NULL,
  `nama_mk` varchar(120) NOT NULL,
  `sks` tinyint(4) NOT NULL,
  `semester` tinyint(4) NOT NULL,
  `kode_prodi` varchar(10) NOT NULL DEFAULT 'TIF',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ;

--
-- Dumping data for table `matakuliah`
--

INSERT INTO `matakuliah` (`kode_mk`, `nama_mk`, `sks`, `semester`, `kode_prodi`, `created_at`) VALUES
('MK101', 'Mata Kuliah Semester 1 - 1', 3, 1, 'TIF', '2026-04-16 17:33:22'),
('MK102', 'Mata Kuliah Semester 1 - 2', 3, 1, 'TI', '2026-04-16 17:33:22'),
('MK103', 'Mata Kuliah Semester 1 - 3', 3, 1, 'DKV', '2026-04-16 17:33:22'),
('MK104', 'Mata Kuliah Semester 1 - 4', 3, 1, 'RETAIL', '2026-04-16 17:33:22'),
('MK105', 'Mata Kuliah Semester 1 - 5', 3, 1, 'TIF', '2026-04-16 17:33:22'),
('MK106', 'Mata Kuliah Semester 1 - 6', 3, 1, 'TI', '2026-04-16 17:33:22'),
('MK107', 'Mata Kuliah Semester 1 - 7', 3, 1, 'DKV', '2026-04-16 17:33:22'),
('MK108', 'Mata Kuliah Semester 1 - 8', 3, 1, 'RETAIL', '2026-04-16 17:33:22'),
('MK201', 'Mata Kuliah Semester 2 - 1', 3, 2, 'TIF', '2026-04-16 17:33:22'),
('MK202', 'Mata Kuliah Semester 2 - 2', 3, 2, 'TI', '2026-04-16 17:33:22'),
('MK203', 'Mata Kuliah Semester 2 - 3', 3, 2, 'DKV', '2026-04-16 17:33:22'),
('MK204', 'Mata Kuliah Semester 2 - 4', 3, 2, 'RETAIL', '2026-04-16 17:33:22'),
('MK205', 'Mata Kuliah Semester 2 - 5', 3, 2, 'TIF', '2026-04-16 17:33:22'),
('MK206', 'Mata Kuliah Semester 2 - 6', 3, 2, 'TI', '2026-04-16 17:33:22'),
('MK207', 'Mata Kuliah Semester 2 - 7', 3, 2, 'DKV', '2026-04-16 17:33:22'),
('MK208', 'Mata Kuliah Semester 2 - 8', 3, 2, 'RETAIL', '2026-04-16 17:33:22'),
('MK301', 'Mata Kuliah Semester 3 - 1', 3, 3, 'TIF', '2026-04-16 17:33:22'),
('MK302', 'Mata Kuliah Semester 3 - 2', 3, 3, 'TI', '2026-04-16 17:33:22'),
('MK303', 'Mata Kuliah Semester 3 - 3', 3, 3, 'DKV', '2026-04-16 17:33:22'),
('MK304', 'Mata Kuliah Semester 3 - 4', 3, 3, 'RETAIL', '2026-04-16 17:33:22'),
('MK305', 'Mata Kuliah Semester 3 - 5', 3, 3, 'TIF', '2026-04-16 17:33:22'),
('MK306', 'Mata Kuliah Semester 3 - 6', 3, 3, 'TI', '2026-04-16 17:33:22'),
('MK307', 'Mata Kuliah Semester 3 - 7', 3, 3, 'DKV', '2026-04-16 17:33:22'),
('MK308', 'Mata Kuliah Semester 3 - 8', 3, 3, 'RETAIL', '2026-04-16 17:33:22'),
('MK401', 'Mata Kuliah Semester 4 - 1', 3, 4, 'TIF', '2026-04-16 17:33:22'),
('MK402', 'Mata Kuliah Semester 4 - 2', 3, 4, 'TI', '2026-04-16 17:33:22'),
('MK403', 'Mata Kuliah Semester 4 - 3', 3, 4, 'DKV', '2026-04-16 17:33:22'),
('MK404', 'Mata Kuliah Semester 4 - 4', 3, 4, 'RETAIL', '2026-04-16 17:33:22'),
('MK405', 'Mata Kuliah Semester 4 - 5', 3, 4, 'TIF', '2026-04-16 17:33:22'),
('MK406', 'Mata Kuliah Semester 4 - 6', 3, 4, 'TI', '2026-04-16 17:33:22'),
('MK407', 'Mata Kuliah Semester 4 - 7', 3, 4, 'DKV', '2026-04-16 17:33:22'),
('MK408', 'Mata Kuliah Semester 4 - 8', 3, 4, 'RETAIL', '2026-04-16 17:33:22'),
('MK501', 'Mata Kuliah Semester 5 - 1', 3, 5, 'TIF', '2026-04-16 17:33:22'),
('MK502', 'Mata Kuliah Semester 5 - 2', 3, 5, 'TI', '2026-04-16 17:33:22'),
('MK503', 'Mata Kuliah Semester 5 - 3', 3, 5, 'DKV', '2026-04-16 17:33:22'),
('MK504', 'Mata Kuliah Semester 5 - 4', 3, 5, 'RETAIL', '2026-04-16 17:33:22'),
('MK505', 'Mata Kuliah Semester 5 - 5', 3, 5, 'TIF', '2026-04-16 17:33:22'),
('MK506', 'Mata Kuliah Semester 5 - 6', 3, 5, 'TI', '2026-04-16 17:33:22'),
('MK507', 'Mata Kuliah Semester 5 - 7', 3, 5, 'DKV', '2026-04-16 17:33:22'),
('MK508', 'Mata Kuliah Semester 5 - 8', 3, 5, 'RETAIL', '2026-04-16 17:33:22'),
('MK601', 'Mata Kuliah Semester 6 - 1', 3, 6, 'TIF', '2026-04-16 17:33:22'),
('MK602', 'Mata Kuliah Semester 6 - 2', 3, 6, 'TI', '2026-04-16 17:33:22'),
('MK603', 'Mata Kuliah Semester 6 - 3', 3, 6, 'DKV', '2026-04-16 17:33:22'),
('MK604', 'Mata Kuliah Semester 6 - 4', 3, 6, 'RETAIL', '2026-04-16 17:33:22'),
('MK605', 'Mata Kuliah Semester 6 - 5', 3, 6, 'TIF', '2026-04-16 17:33:22'),
('MK606', 'Mata Kuliah Semester 6 - 6', 3, 6, 'TI', '2026-04-16 17:33:22'),
('MK607', 'Mata Kuliah Semester 6 - 7', 3, 6, 'DKV', '2026-04-16 17:33:22'),
('MK608', 'Mata Kuliah Semester 6 - 8', 3, 6, 'RETAIL', '2026-04-16 17:33:22'),
('MK701', 'Mata Kuliah Semester 7 - 1', 3, 7, 'TIF', '2026-04-16 17:33:22'),
('MK702', 'Mata Kuliah Semester 7 - 2', 3, 7, 'TI', '2026-04-16 17:33:22'),
('MK703', 'Mata Kuliah Semester 7 - 3', 3, 7, 'DKV', '2026-04-16 17:33:22'),
('MK704', 'Mata Kuliah Semester 7 - 4', 3, 7, 'RETAIL', '2026-04-16 17:33:22'),
('MK705', 'Mata Kuliah Semester 7 - 5', 3, 7, 'TIF', '2026-04-16 17:33:22'),
('MK706', 'Mata Kuliah Semester 7 - 6', 3, 7, 'TI', '2026-04-16 17:33:22'),
('MK707', 'Mata Kuliah Semester 7 - 7', 3, 7, 'DKV', '2026-04-16 17:33:22'),
('MK708', 'Mata Kuliah Semester 7 - 8', 3, 7, 'RETAIL', '2026-04-16 17:33:22'),
('MK801', 'Mata Kuliah Semester 8 - 1', 6, 8, 'TIF', '2026-04-16 17:33:22'),
('MK802', 'Mata Kuliah Semester 8 - 2', 3, 8, 'TI', '2026-04-16 17:33:22'),
('MK803', 'Mata Kuliah Semester 8 - 3', 3, 8, 'DKV', '2026-04-16 17:33:22'),
('MK804', 'Mata Kuliah Semester 8 - 4', 3, 8, 'RETAIL', '2026-04-16 17:33:22'),
('MK805', 'Mata Kuliah Semester 8 - 5', 3, 8, 'TIF', '2026-04-16 17:33:22'),
('MK806', 'Mata Kuliah Semester 8 - 6', 3, 8, 'TI', '2026-04-16 17:33:22'),
('MK807', 'Mata Kuliah Semester 8 - 7', 3, 8, 'DKV', '2026-04-16 17:33:22'),
('MK808', 'Mata Kuliah Semester 8 - 8', 3, 8, 'RETAIL', '2026-04-16 17:33:22');

-- --------------------------------------------------------

--
-- Table structure for table `nilai`
--

CREATE TABLE `nilai` (
  `id` int(11) NOT NULL,
  `krs_id` int(11) NOT NULL,
  `nim` char(5) NOT NULL,
  `kode_mk` varchar(16) NOT NULL,
  `pengampu_id` int(11) NOT NULL,
  `semester` tinyint(4) NOT NULL,
  `tahun_akademik` varchar(9) NOT NULL,
  `nilai_absensi` decimal(5,2) NOT NULL DEFAULT 0.00,
  `nilai_tugas` decimal(5,2) NOT NULL DEFAULT 0.00,
  `nilai_kuis` decimal(5,2) NOT NULL DEFAULT 0.00,
  `nilai_uts` decimal(5,2) NOT NULL DEFAULT 0.00,
  `nilai_uas` decimal(5,2) NOT NULL DEFAULT 0.00,
  `nilai_akhir` decimal(5,2) NOT NULL DEFAULT 0.00,
  `nilai_huruf` enum('A','B','C','D','E') NOT NULL,
  `bobot` decimal(3,2) NOT NULL,
  `created_by` int(11) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ;

--
-- Dumping data for table `nilai`
--

INSERT INTO `nilai` (`id`, `krs_id`, `nim`, `kode_mk`, `pengampu_id`, `semester`, `tahun_akademik`, `nilai_absensi`, `nilai_tugas`, `nilai_kuis`, `nilai_uts`, `nilai_uas`, `nilai_akhir`, `nilai_huruf`, `bobot`, `created_by`, `created_at`, `updated_at`) VALUES
(1, 1, '23003', 'MK103', 2, 1, '2025/2026', 77.00, 77.00, 77.00, 77.00, 77.00, 77.00, 'B', 3.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(2, 2, '23003', 'MK107', 4, 1, '2025/2026', 90.00, 90.00, 90.00, 90.00, 90.00, 90.00, 'A', 4.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(3, 3, '23007', 'MK103', 2, 1, '2025/2026', 90.00, 90.00, 90.00, 90.00, 90.00, 90.00, 'A', 4.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(4, 4, '23007', 'MK107', 4, 1, '2025/2026', 45.00, 45.00, 45.00, 45.00, 45.00, 45.00, 'E', 0.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(5, 5, '23011', 'MK103', 2, 1, '2025/2026', 45.00, 45.00, 45.00, 45.00, 45.00, 45.00, 'E', 0.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(6, 6, '23011', 'MK107', 4, 1, '2025/2026', 55.00, 55.00, 55.00, 55.00, 55.00, 55.00, 'D', 1.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(7, 7, '23015', 'MK103', 2, 1, '2025/2026', 55.00, 55.00, 55.00, 55.00, 55.00, 55.00, 'D', 1.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(8, 8, '23015', 'MK107', 4, 1, '2025/2026', 65.00, 65.00, 65.00, 65.00, 65.00, 65.00, 'C', 2.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(9, 9, '23019', 'MK103', 2, 1, '2025/2026', 65.00, 65.00, 65.00, 65.00, 65.00, 65.00, 'C', 2.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(10, 10, '23019', 'MK107', 4, 1, '2025/2026', 77.00, 77.00, 77.00, 77.00, 77.00, 77.00, 'B', 3.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(11, 11, '23023', 'MK103', 2, 1, '2025/2026', 77.00, 77.00, 77.00, 77.00, 77.00, 77.00, 'B', 3.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(12, 12, '23023', 'MK107', 4, 1, '2025/2026', 90.00, 90.00, 90.00, 90.00, 90.00, 90.00, 'A', 4.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(13, 25, '23002', 'MK102', 17, 1, '2025/2026', 45.00, 45.00, 45.00, 45.00, 45.00, 45.00, 'E', 0.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(14, 26, '23002', 'MK106', 19, 1, '2025/2026', 55.00, 55.00, 55.00, 55.00, 55.00, 55.00, 'D', 1.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(15, 27, '23006', 'MK102', 17, 1, '2025/2026', 55.00, 55.00, 55.00, 55.00, 55.00, 55.00, 'D', 1.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(16, 28, '23006', 'MK106', 19, 1, '2025/2026', 65.00, 65.00, 65.00, 65.00, 65.00, 65.00, 'C', 2.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(17, 29, '23010', 'MK102', 17, 1, '2025/2026', 65.00, 65.00, 65.00, 65.00, 65.00, 65.00, 'C', 2.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(18, 30, '23010', 'MK106', 19, 1, '2025/2026', 77.00, 77.00, 77.00, 77.00, 77.00, 77.00, 'B', 3.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(19, 31, '23014', 'MK102', 17, 1, '2025/2026', 77.00, 77.00, 77.00, 77.00, 77.00, 77.00, 'B', 3.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(20, 32, '23014', 'MK106', 19, 1, '2025/2026', 90.00, 90.00, 90.00, 90.00, 90.00, 90.00, 'A', 4.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(21, 33, '23018', 'MK102', 17, 1, '2025/2026', 90.00, 90.00, 90.00, 90.00, 90.00, 90.00, 'A', 4.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(22, 34, '23018', 'MK106', 19, 1, '2025/2026', 45.00, 45.00, 45.00, 45.00, 45.00, 45.00, 'E', 0.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(23, 35, '23022', 'MK102', 17, 1, '2025/2026', 45.00, 45.00, 45.00, 45.00, 45.00, 45.00, 'E', 0.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(24, 36, '23022', 'MK106', 19, 1, '2025/2026', 55.00, 55.00, 55.00, 55.00, 55.00, 55.00, 'D', 1.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(25, 37, '23001', 'MK101', 26, 1, '2025/2026', 65.00, 65.00, 65.00, 65.00, 65.00, 65.00, 'C', 2.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(26, 38, '23001', 'MK105', 28, 1, '2025/2026', 77.00, 77.00, 77.00, 77.00, 77.00, 77.00, 'B', 3.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(27, 39, '23005', 'MK101', 26, 1, '2025/2026', 77.00, 77.00, 77.00, 77.00, 77.00, 77.00, 'B', 3.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(28, 40, '23005', 'MK105', 28, 1, '2025/2026', 90.00, 90.00, 90.00, 90.00, 90.00, 90.00, 'A', 4.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(29, 41, '23009', 'MK101', 26, 1, '2025/2026', 90.00, 90.00, 90.00, 90.00, 90.00, 90.00, 'A', 4.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(30, 42, '23009', 'MK105', 28, 1, '2025/2026', 45.00, 45.00, 45.00, 45.00, 45.00, 45.00, 'E', 0.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(31, 43, '23013', 'MK101', 26, 1, '2025/2026', 45.00, 45.00, 45.00, 45.00, 45.00, 45.00, 'E', 0.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(32, 44, '23013', 'MK105', 28, 1, '2025/2026', 55.00, 55.00, 55.00, 55.00, 55.00, 55.00, 'D', 1.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(33, 45, '23017', 'MK101', 26, 1, '2025/2026', 55.00, 55.00, 55.00, 55.00, 55.00, 55.00, 'D', 1.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(34, 46, '23017', 'MK105', 28, 1, '2025/2026', 65.00, 65.00, 65.00, 65.00, 65.00, 65.00, 'C', 2.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(35, 47, '23021', 'MK101', 26, 1, '2025/2026', 65.00, 65.00, 65.00, 65.00, 65.00, 65.00, 'C', 2.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22'),
(36, 48, '23021', 'MK105', 28, 1, '2025/2026', 77.00, 77.00, 77.00, 77.00, 77.00, 77.00, 'B', 3.00, 2, '2026-04-16 17:33:22', '2026-04-16 17:33:22');

--
-- Triggers `nilai`
--
DELIMITER $$
CREATE TRIGGER `trg_nilai_calculate_before_insert` BEFORE INSERT ON `nilai` FOR EACH ROW BEGIN
  SET NEW.nilai_huruf = UPPER(TRIM(NEW.nilai_huruf));

  IF NEW.nilai_huruf NOT IN ('A', 'B', 'C', 'D', 'E') THEN
    SET NEW.nilai_huruf = 'E';
  END IF;

  SET NEW.bobot = CASE NEW.nilai_huruf
    WHEN 'A' THEN 4.00
    WHEN 'B' THEN 3.00
    WHEN 'C' THEN 2.00
    WHEN 'D' THEN 1.00
    ELSE 0.00
  END;

  SET NEW.nilai_akhir = CASE NEW.nilai_huruf
    WHEN 'A' THEN 90.00
    WHEN 'B' THEN 80.00
    WHEN 'C' THEN 70.00
    WHEN 'D' THEN 60.00
    ELSE 40.00
  END;

  SET NEW.nilai_absensi = NEW.nilai_akhir;
  SET NEW.nilai_tugas = NEW.nilai_akhir;
  SET NEW.nilai_kuis = NEW.nilai_akhir;
  SET NEW.nilai_uts = NEW.nilai_akhir;
  SET NEW.nilai_uas = NEW.nilai_akhir;
END
$$
DELIMITER ;
DELIMITER $$
CREATE TRIGGER `trg_nilai_calculate_before_update` BEFORE UPDATE ON `nilai` FOR EACH ROW BEGIN
  SET NEW.nilai_huruf = UPPER(TRIM(NEW.nilai_huruf));

  IF NEW.nilai_huruf NOT IN ('A', 'B', 'C', 'D', 'E') THEN
    SET NEW.nilai_huruf = OLD.nilai_huruf;
  END IF;

  SET NEW.bobot = CASE NEW.nilai_huruf
    WHEN 'A' THEN 4.00
    WHEN 'B' THEN 3.00
    WHEN 'C' THEN 2.00
    WHEN 'D' THEN 1.00
    ELSE 0.00
  END;

  SET NEW.nilai_akhir = CASE NEW.nilai_huruf
    WHEN 'A' THEN 90.00
    WHEN 'B' THEN 80.00
    WHEN 'C' THEN 70.00
    WHEN 'D' THEN 60.00
    ELSE 40.00
  END;

  SET NEW.nilai_absensi = NEW.nilai_akhir;
  SET NEW.nilai_tugas = NEW.nilai_akhir;
  SET NEW.nilai_kuis = NEW.nilai_akhir;
  SET NEW.nilai_uts = NEW.nilai_akhir;
  SET NEW.nilai_uas = NEW.nilai_akhir;
END
$$
DELIMITER ;

-- --------------------------------------------------------

--
-- Table structure for table `pembayaran_ukt`
--

CREATE TABLE `pembayaran_ukt` (
  `id` int(11) NOT NULL,
  `nim` char(5) NOT NULL,
  `semester` tinyint(4) NOT NULL,
  `tahun_akademik` varchar(9) NOT NULL,
  `status_lunas` tinyint(1) NOT NULL DEFAULT 0,
  `tanggal_bayar` date DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ;

--
-- Dumping data for table `pembayaran_ukt`
--

INSERT INTO `pembayaran_ukt` (`id`, `nim`, `semester`, `tahun_akademik`, `status_lunas`, `tanggal_bayar`, `created_at`) VALUES
(1, '23003', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(2, '23003', 2, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(3, '23007', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(4, '23007', 2, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(5, '23011', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(6, '23011', 2, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(7, '23015', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(8, '23015', 2, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(9, '23019', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(10, '23019', 2, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(11, '23023', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(12, '23023', 2, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(13, '23004', 1, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(14, '23004', 2, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(15, '23008', 1, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(16, '23008', 2, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(17, '23012', 1, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(18, '23012', 2, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(19, '23016', 1, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(20, '23016', 2, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(21, '23020', 1, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(22, '23020', 2, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(23, '23024', 1, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(24, '23024', 2, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(25, '23002', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(26, '23002', 2, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(27, '23006', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(28, '23006', 2, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(29, '23010', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(30, '23010', 2, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(31, '23014', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(32, '23014', 2, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(33, '23018', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(34, '23018', 2, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(35, '23022', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(36, '23022', 2, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(37, '23001', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(38, '23001', 2, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(39, '23005', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(40, '23005', 2, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(41, '23009', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(42, '23009', 2, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(43, '23013', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(44, '23013', 2, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(45, '23017', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(46, '23017', 2, '2025/2026', 0, NULL, '2026-04-16 17:33:22'),
(47, '23021', 1, '2025/2026', 1, '2026-04-17', '2026-04-16 17:33:22'),
(48, '23021', 2, '2025/2026', 0, NULL, '2026-04-16 17:33:22');

-- --------------------------------------------------------

--
-- Table structure for table `prodi`
--

CREATE TABLE `prodi` (
  `kode_prodi` varchar(10) NOT NULL,
  `nama_prodi` varchar(80) NOT NULL,
  `kode_kelas` varchar(10) NOT NULL,
  `kode_dosen_prodi` varchar(10) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `prodi`
--

INSERT INTO `prodi` (`kode_prodi`, `nama_prodi`, `kode_kelas`, `kode_dosen_prodi`, `created_at`) VALUES
('DKV', 'DKV', 'DKV', 'DSN015', '2026-04-16 17:33:22'),
('RETAIL', 'Retail', 'RETAIL', 'DSN016', '2026-04-16 17:33:22'),
('TI', 'Teknik Industri', 'TI', 'DSN014', '2026-04-16 17:33:22'),
('TIF', 'Teknik Informatika', 'TIF', 'DSN013', '2026-04-16 17:33:22');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `username` varchar(40) NOT NULL,
  `password_hash` char(64) NOT NULL,
  `role` enum('ADMIN','OPERATOR') NOT NULL,
  `nama_lengkap` varchar(100) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `username`, `password_hash`, `role`, `nama_lengkap`, `created_at`) VALUES
(1, 'admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'ADMIN', 'Administrator', '2026-04-16 17:33:22'),
(2, 'operator', 'ec6e1c25258002eb1c67d15c7f45da7945fa4c58778fd7d88faa5e53e3b4698d', 'OPERATOR', 'Operator Akademik', '2026-04-16 17:33:22');

-- --------------------------------------------------------

--
-- Stand-in structure for view `v_dosen_pengampu`
-- (See below for the actual view)
--
CREATE TABLE `v_dosen_pengampu` (
`id` int(11)
,`kode_dosen` varchar(10)
,`nama_dosen` varchar(100)
,`keahlian` varchar(100)
,`kode_mk` varchar(16)
,`nama_mk` varchar(120)
,`sks` tinyint(4)
,`semester` tinyint(4)
,`nama_prodi` varchar(80)
,`tahun_akademik` varchar(9)
,`kelas` varchar(10)
,`bobot_absensi` decimal(5,2)
,`bobot_tugas` decimal(5,2)
,`bobot_kuis` decimal(5,2)
,`bobot_uts` decimal(5,2)
,`bobot_uas` decimal(5,2)
,`formula_penilaian` varchar(59)
);

-- --------------------------------------------------------

--
-- Stand-in structure for view `v_ipk`
-- (See below for the actual view)
--
CREATE TABLE `v_ipk` (
`nim` char(5)
,`nama` varchar(100)
,`ipk` decimal(29,2)
,`total_sks` decimal(25,0)
,`jumlah_matakuliah` bigint(21)
);

-- --------------------------------------------------------

--
-- Stand-in structure for view `v_ip_semester`
-- (See below for the actual view)
--
CREATE TABLE `v_ip_semester` (
`nim` char(5)
,`nama` varchar(100)
,`semester` tinyint(4)
,`ip` decimal(29,2)
,`total_sks` decimal(25,0)
,`jumlah_matakuliah` bigint(21)
);

-- --------------------------------------------------------

--
-- Stand-in structure for view `v_krs_detail`
-- (See below for the actual view)
--
CREATE TABLE `v_krs_detail` (
`id` int(11)
,`nim` char(5)
,`nama` varchar(100)
,`jenis_kelamin` enum('Laki-laki','Perempuan')
,`alamat` varchar(180)
,`kode_kelas` varchar(24)
,`nama_prodi` varchar(80)
,`kode_dosen_wali` varchar(10)
,`dosen_wali` varchar(100)
,`kode_dosen_prodi` varchar(10)
,`dosen_prodi` varchar(100)
,`kode_mk` varchar(16)
,`nama_mk` varchar(120)
,`sks` tinyint(4)
,`semester_mk` tinyint(4)
,`semester` tinyint(4)
,`tahun_akademik` varchar(9)
,`kode_dosen` varchar(10)
,`nama_dosen` varchar(100)
,`kelas_paralel` varchar(10)
,`mengulang` varchar(5)
,`bobot_absensi` decimal(5,2)
,`bobot_tugas` decimal(5,2)
,`bobot_kuis` decimal(5,2)
,`bobot_uts` decimal(5,2)
,`bobot_uas` decimal(5,2)
,`status_ukt` varchar(11)
,`acc_oleh` varchar(10)
,`status_acc` varchar(9)
,`status_krs` varchar(12)
);

-- --------------------------------------------------------

--
-- Stand-in structure for view `v_nilai_detail`
-- (See below for the actual view)
--
CREATE TABLE `v_nilai_detail` (
`krs_id` int(11)
,`nim` char(5)
,`nama` varchar(100)
,`jenis_kelamin` enum('Laki-laki','Perempuan')
,`kode_kelas` varchar(24)
,`nama_prodi` varchar(80)
,`kode_mk` varchar(16)
,`nama_mk` varchar(120)
,`sks` tinyint(4)
,`semester` tinyint(4)
,`tahun_akademik` varchar(9)
,`kode_dosen` varchar(10)
,`nama_dosen` varchar(100)
,`kelas_paralel` varchar(10)
,`mengulang` varchar(5)
,`bobot_absensi` decimal(5,2)
,`bobot_tugas` decimal(5,2)
,`bobot_kuis` decimal(5,2)
,`bobot_uts` decimal(5,2)
,`bobot_uas` decimal(5,2)
,`nilai_absensi` decimal(5,2)
,`nilai_tugas` decimal(5,2)
,`nilai_kuis` decimal(5,2)
,`nilai_uts` decimal(5,2)
,`nilai_uas` decimal(5,2)
,`nilai_akhir` decimal(5,2)
,`nilai_huruf` enum('A','B','C','D','E')
,`bobot` decimal(3,2)
,`kontribusi_absensi` decimal(9,2)
,`kontribusi_tugas` decimal(9,2)
,`kontribusi_kuis` decimal(9,2)
,`kontribusi_uts` decimal(9,2)
,`kontribusi_uas` decimal(9,2)
,`status_ukt` varchar(11)
,`status_krs` varchar(13)
);

-- --------------------------------------------------------

--
-- Structure for view `v_dosen_pengampu`
--
DROP TABLE IF EXISTS `v_dosen_pengampu`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_dosen_pengampu`  AS SELECT `dp`.`id` AS `id`, `dp`.`kode_dosen` AS `kode_dosen`, `d`.`nama_dosen` AS `nama_dosen`, `d`.`keahlian` AS `keahlian`, `dp`.`kode_mk` AS `kode_mk`, `mk`.`nama_mk` AS `nama_mk`, `mk`.`sks` AS `sks`, `mk`.`semester` AS `semester`, `p`.`nama_prodi` AS `nama_prodi`, `dp`.`tahun_akademik` AS `tahun_akademik`, `dp`.`kelas` AS `kelas`, `dp`.`bobot_absensi` AS `bobot_absensi`, `dp`.`bobot_tugas` AS `bobot_tugas`, `dp`.`bobot_kuis` AS `bobot_kuis`, `dp`.`bobot_uts` AS `bobot_uts`, `dp`.`bobot_uas` AS `bobot_uas`, concat(`dp`.`bobot_absensi`,'% + ',`dp`.`bobot_tugas`,'% + ',`dp`.`bobot_kuis`,'% + ',`dp`.`bobot_uts`,'% + ',`dp`.`bobot_uas`,'% = 100%') AS `formula_penilaian` FROM (((`dosen_pengampu` `dp` join `dosen` `d` on(`d`.`kode_dosen` = `dp`.`kode_dosen`)) join `matakuliah` `mk` on(`mk`.`kode_mk` = `dp`.`kode_mk`)) join `prodi` `p` on(`p`.`kode_prodi` = `mk`.`kode_prodi`)) ;

-- --------------------------------------------------------

--
-- Structure for view `v_ipk`
--
DROP TABLE IF EXISTS `v_ipk`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_ipk`  AS SELECT `n`.`nim` AS `nim`, `m`.`nama` AS `nama`, round(sum(`mk`.`sks` * `n`.`bobot`) / sum(`mk`.`sks`),2) AS `ipk`, sum(`mk`.`sks`) AS `total_sks`, count(0) AS `jumlah_matakuliah` FROM ((`nilai` `n` join `mahasiswa` `m` on(`m`.`nim` = `n`.`nim`)) join `matakuliah` `mk` on(`mk`.`kode_mk` = `n`.`kode_mk`)) GROUP BY `n`.`nim`, `m`.`nama` ;

-- --------------------------------------------------------

--
-- Structure for view `v_ip_semester`
--
DROP TABLE IF EXISTS `v_ip_semester`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_ip_semester`  AS SELECT `n`.`nim` AS `nim`, `m`.`nama` AS `nama`, `n`.`semester` AS `semester`, round(sum(`mk`.`sks` * `n`.`bobot`) / sum(`mk`.`sks`),2) AS `ip`, sum(`mk`.`sks`) AS `total_sks`, count(0) AS `jumlah_matakuliah` FROM ((`nilai` `n` join `mahasiswa` `m` on(`m`.`nim` = `n`.`nim`)) join `matakuliah` `mk` on(`mk`.`kode_mk` = `n`.`kode_mk`)) GROUP BY `n`.`nim`, `m`.`nama`, `n`.`semester` ;

-- --------------------------------------------------------

--
-- Structure for view `v_krs_detail`
--
DROP TABLE IF EXISTS `v_krs_detail`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_krs_detail`  AS SELECT `k`.`id` AS `id`, `k`.`nim` AS `nim`, `m`.`nama` AS `nama`, `m`.`jenis_kelamin` AS `jenis_kelamin`, `m`.`alamat` AS `alamat`, `m`.`kode_kelas` AS `kode_kelas`, `p`.`nama_prodi` AS `nama_prodi`, `m`.`kode_dosen_wali` AS `kode_dosen_wali`, `dw`.`nama_dosen` AS `dosen_wali`, `p`.`kode_dosen_prodi` AS `kode_dosen_prodi`, `dp`.`nama_dosen` AS `dosen_prodi`, `k`.`kode_mk` AS `kode_mk`, `mk`.`nama_mk` AS `nama_mk`, `mk`.`sks` AS `sks`, `mk`.`semester` AS `semester_mk`, `k`.`semester` AS `semester`, `k`.`tahun_akademik` AS `tahun_akademik`, `peng`.`kode_dosen` AS `kode_dosen`, `d`.`nama_dosen` AS `nama_dosen`, `peng`.`kelas` AS `kelas_paralel`, if(`k`.`is_mengulang` = 1,'Ya','Tidak') AS `mengulang`, `peng`.`bobot_absensi` AS `bobot_absensi`, `peng`.`bobot_tugas` AS `bobot_tugas`, `peng`.`bobot_kuis` AS `bobot_kuis`, `peng`.`bobot_uts` AS `bobot_uts`, `peng`.`bobot_uas` AS `bobot_uas`, if(`k`.`ukt_lunas` = 1,'Lunas','Belum Lunas') AS `status_ukt`, CASE WHEN `k`.`acc_dosen_wali` = 1 THEN 'Dosen Wali' WHEN `k`.`acc_dosen_prodi` = 1 THEN 'Kaprodi' ELSE '-' END AS `acc_oleh`, if(`k`.`ukt_lunas` = 1 and (`k`.`acc_dosen_wali` = 1 or `k`.`acc_dosen_prodi` = 1),'ACC','Belum ACC') AS `status_acc`, CASE WHEN `k`.`ukt_lunas` = 1 AND (`k`.`acc_dosen_wali` = 1 OR `k`.`acc_dosen_prodi` = 1) THEN 'Disetujui' WHEN `k`.`ukt_lunas` = 0 THEN 'Menunggu UKT' ELSE 'Menunggu ACC' END AS `status_krs` FROM (((((((`krs` `k` join `mahasiswa` `m` on(`m`.`nim` = `k`.`nim`)) left join `prodi` `p` on(`p`.`kode_prodi` = `m`.`kode_prodi`)) left join `dosen` `dw` on(`dw`.`kode_dosen` = `m`.`kode_dosen_wali`)) left join `dosen` `dp` on(`dp`.`kode_dosen` = `p`.`kode_dosen_prodi`)) join `matakuliah` `mk` on(`mk`.`kode_mk` = `k`.`kode_mk`)) join `dosen_pengampu` `peng` on(`peng`.`id` = `k`.`pengampu_id`)) join `dosen` `d` on(`d`.`kode_dosen` = `peng`.`kode_dosen`)) ;

-- --------------------------------------------------------

--
-- Structure for view `v_nilai_detail`
--
DROP TABLE IF EXISTS `v_nilai_detail`;

CREATE ALGORITHM=UNDEFINED DEFINER=`root`@`localhost` SQL SECURITY DEFINER VIEW `v_nilai_detail`  AS SELECT `k`.`id` AS `krs_id`, `k`.`nim` AS `nim`, `m`.`nama` AS `nama`, `m`.`jenis_kelamin` AS `jenis_kelamin`, `m`.`kode_kelas` AS `kode_kelas`, `p`.`nama_prodi` AS `nama_prodi`, `k`.`kode_mk` AS `kode_mk`, `mk`.`nama_mk` AS `nama_mk`, `mk`.`sks` AS `sks`, `k`.`semester` AS `semester`, `k`.`tahun_akademik` AS `tahun_akademik`, `peng`.`kode_dosen` AS `kode_dosen`, `d`.`nama_dosen` AS `nama_dosen`, `peng`.`kelas` AS `kelas_paralel`, if(`k`.`is_mengulang` = 1,'Ya','Tidak') AS `mengulang`, `peng`.`bobot_absensi` AS `bobot_absensi`, `peng`.`bobot_tugas` AS `bobot_tugas`, `peng`.`bobot_kuis` AS `bobot_kuis`, `peng`.`bobot_uts` AS `bobot_uts`, `peng`.`bobot_uas` AS `bobot_uas`, `n`.`nilai_absensi` AS `nilai_absensi`, `n`.`nilai_tugas` AS `nilai_tugas`, `n`.`nilai_kuis` AS `nilai_kuis`, `n`.`nilai_uts` AS `nilai_uts`, `n`.`nilai_uas` AS `nilai_uas`, `n`.`nilai_akhir` AS `nilai_akhir`, `n`.`nilai_huruf` AS `nilai_huruf`, `n`.`bobot` AS `bobot`, round(`n`.`nilai_absensi` * `peng`.`bobot_absensi` / 100,2) AS `kontribusi_absensi`, round(`n`.`nilai_tugas` * `peng`.`bobot_tugas` / 100,2) AS `kontribusi_tugas`, round(`n`.`nilai_kuis` * `peng`.`bobot_kuis` / 100,2) AS `kontribusi_kuis`, round(`n`.`nilai_uts` * `peng`.`bobot_uts` / 100,2) AS `kontribusi_uts`, round(`n`.`nilai_uas` * `peng`.`bobot_uas` / 100,2) AS `kontribusi_uas`, if(`k`.`ukt_lunas` = 1,'Lunas','Belum Lunas') AS `status_ukt`, if(`k`.`ukt_lunas` = 1 and (`k`.`acc_dosen_wali` = 1 or `k`.`acc_dosen_prodi` = 1),'Disetujui','Belum Lengkap') AS `status_krs` FROM ((((((`krs` `k` join `mahasiswa` `m` on(`m`.`nim` = `k`.`nim`)) left join `prodi` `p` on(`p`.`kode_prodi` = `m`.`kode_prodi`)) join `matakuliah` `mk` on(`mk`.`kode_mk` = `k`.`kode_mk`)) join `dosen_pengampu` `peng` on(`peng`.`id` = `k`.`pengampu_id`)) join `dosen` `d` on(`d`.`kode_dosen` = `peng`.`kode_dosen`)) left join `nilai` `n` on(`n`.`krs_id` = `k`.`id`)) ;

--
-- Indexes for dumped tables
--

--
-- Indexes for table `dosen`
--
ALTER TABLE `dosen`
  ADD PRIMARY KEY (`kode_dosen`);

--
-- Indexes for table `dosen_pengampu`
--
ALTER TABLE `dosen_pengampu`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `uq_pengampu_dosen_mk_tahun` (`kode_dosen`,`kode_mk`,`tahun_akademik`,`kelas`),
  ADD KEY `fk_pengampu_mk` (`kode_mk`),
  ADD KEY `fk_pengampu_created_by` (`created_by`);

--
-- Indexes for table `krs`
--
ALTER TABLE `krs`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `uq_krs_mahasiswa_mk_semester_tahun` (`nim`,`kode_mk`,`semester`,`tahun_akademik`),
  ADD KEY `fk_krs_mk` (`kode_mk`),
  ADD KEY `fk_krs_created_by` (`created_by`),
  ADD KEY `idx_krs_nim` (`nim`),
  ADD KEY `idx_krs_semester` (`semester`),
  ADD KEY `idx_krs_pengampu` (`pengampu_id`);

--
-- Indexes for table `mahasiswa`
--
ALTER TABLE `mahasiswa`
  ADD PRIMARY KEY (`nim`),
  ADD KEY `fk_mahasiswa_prodi` (`kode_prodi`),
  ADD KEY `fk_mahasiswa_dosen_wali` (`kode_dosen_wali`);

--
-- Indexes for table `matakuliah`
--
ALTER TABLE `matakuliah`
  ADD PRIMARY KEY (`kode_mk`),
  ADD UNIQUE KEY `uq_mk_prodi_semester_nama` (`kode_prodi`,`semester`,`nama_mk`);

--
-- Indexes for table `nilai`
--
ALTER TABLE `nilai`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `krs_id` (`krs_id`),
  ADD UNIQUE KEY `uq_nilai_mahasiswa_mk_semester_tahun` (`nim`,`kode_mk`,`semester`,`tahun_akademik`),
  ADD KEY `fk_nilai_mk` (`kode_mk`),
  ADD KEY `fk_nilai_pengampu` (`pengampu_id`),
  ADD KEY `fk_nilai_created_by` (`created_by`);

--
-- Indexes for table `pembayaran_ukt`
--
ALTER TABLE `pembayaran_ukt`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `uq_ukt_mahasiswa_semester_tahun` (`nim`,`semester`,`tahun_akademik`);

--
-- Indexes for table `prodi`
--
ALTER TABLE `prodi`
  ADD PRIMARY KEY (`kode_prodi`),
  ADD UNIQUE KEY `nama_prodi` (`nama_prodi`),
  ADD UNIQUE KEY `kode_kelas` (`kode_kelas`),
  ADD KEY `fk_prodi_dosen` (`kode_dosen_prodi`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `dosen_pengampu`
--
ALTER TABLE `dosen_pengampu`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `krs`
--
ALTER TABLE `krs`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `nilai`
--
ALTER TABLE `nilai`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `pembayaran_ukt`
--
ALTER TABLE `pembayaran_ukt`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `dosen_pengampu`
--
ALTER TABLE `dosen_pengampu`
  ADD CONSTRAINT `fk_pengampu_created_by` FOREIGN KEY (`created_by`) REFERENCES `users` (`id`) ON DELETE SET NULL ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_pengampu_dosen` FOREIGN KEY (`kode_dosen`) REFERENCES `dosen` (`kode_dosen`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_pengampu_mk` FOREIGN KEY (`kode_mk`) REFERENCES `matakuliah` (`kode_mk`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `krs`
--
ALTER TABLE `krs`
  ADD CONSTRAINT `fk_krs_created_by` FOREIGN KEY (`created_by`) REFERENCES `users` (`id`) ON DELETE SET NULL ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_krs_mahasiswa` FOREIGN KEY (`nim`) REFERENCES `mahasiswa` (`nim`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_krs_mk` FOREIGN KEY (`kode_mk`) REFERENCES `matakuliah` (`kode_mk`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_krs_pengampu` FOREIGN KEY (`pengampu_id`) REFERENCES `dosen_pengampu` (`id`) ON UPDATE CASCADE;

--
-- Constraints for table `mahasiswa`
--
ALTER TABLE `mahasiswa`
  ADD CONSTRAINT `fk_mahasiswa_dosen_wali` FOREIGN KEY (`kode_dosen_wali`) REFERENCES `dosen` (`kode_dosen`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_mahasiswa_prodi` FOREIGN KEY (`kode_prodi`) REFERENCES `prodi` (`kode_prodi`) ON UPDATE CASCADE;

--
-- Constraints for table `matakuliah`
--
ALTER TABLE `matakuliah`
  ADD CONSTRAINT `fk_mk_prodi` FOREIGN KEY (`kode_prodi`) REFERENCES `prodi` (`kode_prodi`) ON UPDATE CASCADE;

--
-- Constraints for table `nilai`
--
ALTER TABLE `nilai`
  ADD CONSTRAINT `fk_nilai_created_by` FOREIGN KEY (`created_by`) REFERENCES `users` (`id`) ON DELETE SET NULL ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_nilai_krs` FOREIGN KEY (`krs_id`) REFERENCES `krs` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_nilai_mahasiswa` FOREIGN KEY (`nim`) REFERENCES `mahasiswa` (`nim`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_nilai_mk` FOREIGN KEY (`kode_mk`) REFERENCES `matakuliah` (`kode_mk`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_nilai_pengampu` FOREIGN KEY (`pengampu_id`) REFERENCES `dosen_pengampu` (`id`) ON UPDATE CASCADE;

--
-- Constraints for table `pembayaran_ukt`
--
ALTER TABLE `pembayaran_ukt`
  ADD CONSTRAINT `fk_ukt_mahasiswa` FOREIGN KEY (`nim`) REFERENCES `mahasiswa` (`nim`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `prodi`
--
ALTER TABLE `prodi`
  ADD CONSTRAINT `fk_prodi_dosen` FOREIGN KEY (`kode_dosen_prodi`) REFERENCES `dosen` (`kode_dosen`) ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
