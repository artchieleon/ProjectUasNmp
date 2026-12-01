<?php
require_once "koneksi.php";

$event_id = $_POST['event_id'];

$cek = $conn->prepare("SELECT COUNT(*) FROM bookmark WHERE event_id=?");
$cek->bind_param("i", $event_id);
$cek->execute();
$cek->bind_result($jumlah);
$cek->fetch();
$cek->close();

if ($jumlah > 0) {
  $arr = ["sukses" => true, "pesan" => "Event sudah ada di bookmark"];
} else {
  $stmt = $conn->prepare("INSERT INTO bookmark (event_id) VALUES (?)");
  $stmt->bind_param("i", $event_id);
  if ($stmt->execute()) {
    $arr = ["sukses" => true, "pesan" => "Event ditambahkan ke bookmark"];
  } else {
    $arr = ["sukses" => false, "pesan" => "Gagal menambah bookmark"];
  }
  $stmt->close();
}
echo json_encode($arr);
$conn->close();
?>
