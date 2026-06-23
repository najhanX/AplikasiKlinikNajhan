-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jun 22, 2026 at 07:15 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET FOREIGN_KEY_CHECKS=0;
SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `db_klinik_231011403288`
--

CREATE DATABASE IF NOT EXISTS db_klinik_231011403288 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

--
-- DELETE FROM before insert `dokter`
--

DELETE FROM `dokter`;
--
-- Dumping data for table `dokter`
--

INSERT INTO `dokter` (`id_dokter`, `kode_dokter`, `nama_dokter`, `spesialis`, `no_hp`, `alamat`) VALUES
(1, 'DK001', 'dr. Andi Pratama', 'Dokter Umum', '082111111001', 'Serang'),
(2, 'DK002', 'dr. Siti Aminah', 'Dokter Gigi', '082111111002', 'Cilegon'),
(3, 'DK003', 'dr. Budi Santoso', 'Dokter Anak', '082111111003', 'Pandeglang');

--
-- DELETE FROM before insert `obat`
--

DELETE FROM `obat`;
--
-- Dumping data for table `obat`
--

INSERT INTO `obat` (`id_obat`, `kode_obat`, `nama_obat`, `jenis_obat`, `stok`, `harga`) VALUES
(1, 'OB001', 'Paracetamol', 'Tablet', 95, 5000.00),
(2, 'OB002', 'Amoxicillin', 'Kapsul', 77, 8000.00),
(3, 'OB003', 'Ibuprofen', 'Tablet', 67, 7000.00),
(4, 'OB004', 'Cetirizine', 'Tablet', 60, 6000.00),
(5, 'OB005', 'OBH Combi', 'Sirup', 36, 15000.00),
(6, 'OB006', 'Antasida Doen', 'Tablet', 90, 4000.00),
(7, 'OB007', 'Vitamin C', 'Tablet', 120, 3000.00),
(8, 'OB008', 'Betadine', 'Cairan', 35, 18000.00),
(9, 'OB009', 'Salep Kulit', 'Salep', 45, 12000.00),
(10, 'OB010', 'Oralit', 'Sachet', 100, 2500.00);

--
-- DELETE FROM before insert `pasien`
--

DELETE FROM `pasien`;
--
-- Dumping data for table `pasien`
--

INSERT INTO `pasien` (`id_pasien`, `nik`, `nama`, `jenis_kelamin`, `alamat`, `no_hp`) VALUES
(1, '3604091908090005', 'Muhammad Najhan Tsaani', 'Laki-laki', 'Kp. Pasir Gadung, Serang', '081234567001'),
(2, '3604091507010001', 'Agus Saputra', 'Laki-laki', 'Cikande, Serang', '081234567002'),
(3, '3604092206020002', 'Mona Oktaviani', 'Perempuan', 'Kragilan, Serang', '081234567003'),
(4, '3604091105030003', 'Rizky Ramadhan', 'Laki-laki', 'Ciruas, Serang', '081234567004'),
(5, '3604092508040004', 'Siti Nurhaliza', 'Perempuan', 'Walantaka, Serang', '081234567005'),
(6, '3604090709050006', 'Ahmad Fauzi', 'Laki-laki', 'Taktakan, Serang', '081234567006'),
(7, '3604091807060007', 'Dewi Anggraini', 'Perempuan', 'Carenang, Serang', '081234567007'),
(8, '3604090308070008', 'Fajar Maulana', 'Laki-laki', 'Baros, Serang', '081234567008'),
(9, '3604091209080009', 'Nabila Putri', 'Perempuan', 'Petir, Serang', '081234567009'),
(10, '3604092906090010', 'Rani Amelia', 'Perempuan', 'Pamarayan, Serang', '081234567010');

--
-- DELETE FROM before insert `pemeriksaan`
--

DELETE FROM `pemeriksaan`;
--
-- Dumping data for table `pemeriksaan`
--

INSERT INTO `pemeriksaan` (`id_pemeriksaan`, `tanggal`, `id_pasien`, `id_dokter`, `keluhan`, `diagnosa`, `tindakan`, `biaya`, `status`) VALUES
(1, '2026-06-22', 1, 1, 'Demam dan sakit kepala', 'Gejala flu ringan', 'Pemeriksaan suhu tubuh dan pemberian obat', 60000.00, 'Selesai'),
(2, '2026-06-22', 2, 2, 'Sakit gigi', 'Gigi berlubang', 'Pemeriksaan gigi dan pemberian obat nyeri', 74000.00, 'Selesai'),
(3, '2026-06-23', 3, 1, 'Batuk dan pilek', 'Infeksi saluran pernapasan ringan', 'Pemeriksaan umum dan pemberian resep', 40000.00, 'Selesai'),
(4, '2026-06-24', 4, 1, 'Nyeri perut', 'Gangguan lambung', 'Pemeriksaan fisik dan pemberian obat lambung', 45000.00, 'Selesai'),
(5, '2026-06-25', 5, 3, 'Anak demam', 'Demam ringan pada anak', 'Pemeriksaan anak dan pemberian obat penurun panas', 115000.00, 'Selesai'),
(7, '2026-06-23', 1, 1, 'Panas Tinggi, kepala pusing Muter Muter', 'Demam dan vertigo', 'Pemeriksaan', 21000.00, 'Selesai');

--
-- DELETE FROM before insert `resep_obat`
--

DELETE FROM `resep_obat`;
--
-- Dumping data for table `resep_obat`
--

INSERT INTO `resep_obat` (`id_resep`, `id_pemeriksaan`, `id_obat`, `jumlah`, `aturan_pakai`, `subtotal`, `created_at`) VALUES
(1, 1, 1, 5, '3x1 setelah makan', 25000.00, '2026-06-22 17:07:18'),
(2, 2, 2, 3, '2x1 setelah makan', 24000.00, '2026-06-22 17:07:18'),
(3, 5, 5, 4, '3x1 sehari', 60000.00, '2026-06-22 17:07:18'),
(4, 7, 3, 3, '3x1 setelah makan', 21000.00, '2026-06-22 17:11:08');

--
-- DELETE FROM before insert `users`
--

DELETE FROM `users`;
--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id_user`, `username`, `password`) VALUES
(1, 'admin', 'admin');
SET FOREIGN_KEY_CHECKS=1;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
