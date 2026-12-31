-- Pakai hanya jika pbo2_perpustakaan.sql Anda belum memiliki tabel pengguna.
-- Tempel di bagian akhir skrip tersebut.
USE pbo2_perpustakaan;

CREATE TABLE IF NOT EXISTS pengguna (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    username      VARCHAR(50)  NOT NULL UNIQUE,
    password_hash CHAR(64)     NOT NULL,
    nama          VARCHAR(100) NOT NULL
);

INSERT IGNORE INTO pengguna (username, password_hash, nama) VALUES
    ('admin',   SHA2('admin123', 256),   'Administrator'),
    ('petugas', SHA2('petugas123', 256), 'Petugas Perpustakaan');
