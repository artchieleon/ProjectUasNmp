<?php
require_once "koneksi.php";

$event_id = $_POST['event_id'];
$nama = $_POST['nama'];
$nrp = $_POST['nrp'];

$cek = $conn->prepare("SELECT COUNT(*) FROM pendaftaran WHERE event_id=? AND nrp=?");
$cek->bind_param("is", $event_id, $nrp);
$cek->execute();
$cek->bind_result($jumlah);
$cek->fetch();
$cek->close();

if ($jumlah > 0) {
  $arr = ["sukses" => false, "pesan" => "NRP ini sudah terdaftar di event tersebut"];
} else {
  $stmt = $conn->prepare("INSERT INTO pendaftaran (event_id, nama, nrp) VALUES (?, ?, ?)");
  $stmt->bind_param("iss", $event_id, $nama, $nrp);
  if ($stmt->execute()) {
    $arr = ["sukses" => true, "pesan" => "Pendaftaran berhasil"];
  } else {
    $arr = ["sukses" => false, "pesan" => "Gagal menyimpan pendaftaran"];
  }
  $stmt->close();
}
echo json_encode($arr);
$conn->close();
?>
