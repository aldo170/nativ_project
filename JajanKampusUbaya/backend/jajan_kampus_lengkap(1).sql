USE jajan_kampus_ubaya;

-- Pilih jajan_kampus_ubaya sebelum Import. Harga dan nama gerai adalah contoh.
CREATE TABLE kuliner (
    id INT NOT NULL AUTO_INCREMENT,
    nama_menu VARCHAR(100) NOT NULL,
    nama_tempat VARCHAR(100) NOT NULL,
    kategori VARCHAR(20) NOT NULL,
    harga INT NOT NULL,
    bisa_bungkus TINYINT NOT NULL,
    deskripsi TEXT NOT NULL,
    alamat VARCHAR(255) NOT NULL,
    latitude DECIMAL(9, 6) NULL,
    longitude DECIMAL(9, 6) NULL,
    PRIMARY KEY (id)
) DEFAULT CHARSET = utf8mb4;

INSERT INTO kuliner (
    id, nama_menu, nama_tempat, kategori, harga, bisa_bungkus,
    deskripsi, alamat, latitude, longitude
)
VALUES
    (1, 'Nasi Ayam', 'Kantin Utama', 'Makanan', 15000, 1,
     'Nasi dengan ayam dan sambal.', 'Kantin Utama (lokasi latihan)', NULL, NULL),
    (2, 'Nasi Pecel', 'Kantin Utama', 'Makanan', 12000, 0,
     'Nasi dengan sayur dan bumbu kacang.', 'Kantin Utama (lokasi latihan)', NULL, NULL),
    (3, 'Nasi Campur', 'Warung Pojok', 'Makanan', 18000, 1,
     'Nasi dengan lauk campur.', 'Warung Pojok (lokasi latihan)', NULL, NULL),
    (4, 'Es Teh', 'Kedai Segar', 'Minuman', 5000, 1,
     'Teh dingin.', 'Kedai Segar (lokasi latihan)', NULL, NULL),
    (5, 'Jus Mangga', 'Kedai Segar', 'Minuman', 16000, 0,
     'Jus mangga segar.', 'Kedai Segar (lokasi latihan)', NULL, NULL),
    (6, 'Risol', 'Kantin Utama', 'Camilan', 8000, 1,
     'Risol isi sayuran.', 'Kantin Utama (lokasi latihan)', NULL, NULL),
    (7, 'Roti Bakar', 'Kedai Sore', 'Camilan', 17000, 1,
     'Roti bakar isi cokelat.', 'Kedai Sore (lokasi latihan)', NULL, NULL),
    (8, 'Mi Ayam', 'Warung Pojok', 'Makanan', 14000, 1,
     'Mi dengan potongan ayam.', 'Warung Pojok (lokasi latihan)', NULL, NULL),
    (9, 'Air Mineral', 'Kantin Utama', 'Minuman', 4000, 1,
     'Air mineral dalam botol.', 'Kantin Utama (lokasi latihan)', NULL, NULL),
    (10, 'Pisang Goreng', 'Kedai Sore', 'Camilan', 10000, 0,
     'Pisang goreng hangat.', 'Kedai Sore (lokasi latihan)', NULL, NULL);

-- Tujuh menu Kantin Kluwih dan Kantin Center Ubaya.
INSERT INTO kuliner (
    nama_menu, nama_tempat, kategori, harga, bisa_bungkus,
    deskripsi, alamat, latitude, longitude
)
VALUES
    ('Katsu Curry Rice', 'Bento Kakak-Adik', 'Makanan', 19000, 1,
     'Nasi dengan katsu dan saus kari.', 'Kantin Kluwih Ubaya', -7.321628, 112.768222),
    ('Spaghetti', 'Sego Njamoer', 'Makanan', 16000, 1,
     'Spaghetti dengan pilihan varian.', 'Kantin Kluwih Ubaya', -7.321628, 112.768222),
    ('Chicken Crispy', 'Harvest Chicken', 'Makanan', 19000, 1,
     'Ayam goreng tepung renyah.', 'Kantin Kluwih Ubaya', -7.321628, 112.768222),
    ('Fillet', 'Kuliner Bu Neli', 'Makanan', 14000, 1,
     'Menu fillet dari Kuliner Bu Neli.', 'Kantin Center Ubaya', -7.319107, 112.769134),
    ('4T', 'Hartono', 'Makanan', 13500, 1,
     'Menu 4T dari Hartono.', 'Kantin Center Ubaya', -7.319107, 112.769134),
    ('Nasi Bakar', 'Hartono', 'Makanan', 18000, 1,
     'Nasi bakar dari Hartono.', 'Kantin Center Ubaya', -7.319107, 112.769134),
    ('Jamur Crispy + Ayam', 'Jamoer', 'Makanan', 17000, 1,
     'Jamur crispy dengan ayam.', 'Kantin Center Ubaya', -7.319107, 112.769134);
