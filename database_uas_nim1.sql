-- Script Database UAS Pemrograman Berorientasi Obyek (Java II)
-- Studi Kasus Digit Akhir NIM 1: Aplikasi Pendataan Obat & Alat Kesehatan Apotek
-- Ganti UAS_NIM1 sesuai dengan NIM lengkap Anda (misal: UAS_231011700001)

CREATE DATABASE IF NOT EXISTS `UAS_NIM1`;
USE `UAS_NIM1`;

-- 1. Tabel Login (tb_login)
CREATE TABLE IF NOT EXISTS `tb_login` (
  `username` VARCHAR(50) NOT NULL,
  `password` VARCHAR(100) NOT NULL,
  `nama_lengkap` VARCHAR(100) DEFAULT NULL,
  PRIMARY KEY (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO `tb_login` (`username`, `password`, `nama_lengkap`) VALUES
('admin', 'admin123', 'Administrator Apotek'),
('apoteker', 'apoteker123', 'Apoteker Penanggung Jawab');

-- 2. Tabel Utama (tb_obat) - Minimal 8 kolom sesuai semua komponen GUI Swing
CREATE TABLE IF NOT EXISTS `tb_obat` (
  `kode_obat` VARCHAR(20) NOT NULL,
  `nama_obat` VARCHAR(100) NOT NULL,
  `jenis_produk` VARCHAR(30) NOT NULL,
  `kategori` VARCHAR(50) NOT NULL,
  `tgl_kadaluarsa` DATE NOT NULL,
  `satuan` VARCHAR(30) NOT NULL,
  `stok` INT(11) NOT NULL,
  `harga` DOUBLE NOT NULL,
  `keterangan` TEXT NOT NULL,
  PRIMARY KEY (`kode_obat`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO `tb_obat` (`kode_obat`, `nama_obat`, `jenis_produk`, `kategori`, `tgl_kadaluarsa`, `satuan`, `stok`, `harga`, `keterangan`) VALUES
('OBT-001', 'Paracetamol 500mg', 'Obat', 'Obat Bebas', '2028-05-15', 'Strip', 120, 8500, 'Obat penurun demam dan pereda nyeri ringan'),
('OBT-002', 'Amoxicillin 500mg', 'Obat', 'Obat Keras', '2027-11-20', 'Strip', 65, 15000, 'Antibiotik, wajib menggunakan resep dokter'),
('ALK-001', 'Termometer Digital Omron', 'Alat Kesehatan', 'Alkes Diagnostik', '2030-01-10', 'Unit', 25, 65000, 'Alat pengukur suhu tubuh digital akurat'),
('ALK-002', 'Masker Medis 3 Ply (Box 50)', 'Alat Kesehatan', 'Alkes Habis Pakai', '2029-08-01', 'Box', 80, 35000, 'Masker bedah sekali pakai 3 lapisan pelindung');
