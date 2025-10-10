-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 10 Okt 2025 pada 16.16
-- Versi server: 10.4.32-MariaDB
-- Versi PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `manajemen_daftar_festival_budaya`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `festival`
--

CREATE TABLE `festival` (
  `id` int(11) NOT NULL,
  `namaFestival` varchar(100) NOT NULL,
  `asal` varchar(100) NOT NULL,
  `tanggalPelaksanaan` varchar(50) NOT NULL,
  `jenisFestival` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `festival`
--

INSERT INTO `festival` (`id`, `namaFestival`, `asal`, `tanggalPelaksanaan`, `jenisFestival`) VALUES
(1, 'Festival Danau Sentarum', 'Kalimantan Barat', '10 Oktober 2025', 'Tradisional'),
(2, 'Festival Reog Ponorogo', 'Jawa Timur', '15 Mei 2025', 'Seni Pertunjukan'),
(3, 'Festival Tabuik', 'Sumatera Barat', '25 Agustus 2025', 'Tradisi Budaya'),
(5, 'Festival Karapan Sapi', 'Madura', '5 September 2025', 'Tradisional'),
(6, 'Festival Erau', 'Kalimantan Timur', '22 September 2025', 'Seni Pertunjukan');

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `festival`
--
ALTER TABLE `festival`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT untuk tabel yang dibuang
--

--
-- AUTO_INCREMENT untuk tabel `festival`
--
ALTER TABLE `festival`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
