<?php

header('Content-Type: application/json; charset=utf-8');

mysqli_report(MYSQLI_REPORT_ERROR | MYSQLI_REPORT_STRICT);

try {
    $koneksi = new mysqli('127.0.0.1', 'root', '', 'jajan_kampus_ubaya');
    $koneksi->set_charset('utf8mb4');

    $sql = 'SELECT id, nama_menu, nama_tempat, kategori, harga, bisa_bungkus,
                   deskripsi, alamat, latitude, longitude
            FROM kuliner';
    $kategori = $_POST['kategori'] ?? '';
    if ($kategori !== '' && $kategori !== 'Semua') {
        $stmt = $koneksi->prepare($sql . ' WHERE kategori = ? ORDER BY id');
        $stmt->bind_param('s', $kategori);
    } else {
        $stmt = $koneksi->prepare($sql . ' ORDER BY id');
    }
    $stmt->execute();
    $hasil = $stmt->get_result();

    $daftar = [];
    while ($baris = $hasil->fetch_assoc()) {
        $baris['id'] = (int) $baris['id'];
        $baris['harga'] = (int) $baris['harga'];
        $baris['bisa_bungkus'] = ((int) $baris['bisa_bungkus'] === 1);
        $baris['latitude'] = $baris['latitude'] === null ? null : (float) $baris['latitude'];
        $baris['longitude'] = $baris['longitude'] === null ? null : (float) $baris['longitude'];
        $daftar[] = $baris;
    }

    echo json_encode(['result' => 'SUCCESS', 'data' => $daftar]);
} catch (mysqli_sql_exception $error) {
    error_log($error->getMessage());
    echo json_encode([
        'result' => 'ERROR',
        'message' => 'Database kuliner gagal dibaca. Periksa MySQL dan tabel kuliner.'
    ]);
}
