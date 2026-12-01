<?php
require_once "koneksi.php";

$event_id = $_POST['event_id'];

$stmt = $conn->prepare("DELETE FROM bookmark WHERE event_id=?");
$stmt->bind_param("i", $event_id);
if ($stmt->execute()) {
  $arr = ["sukses" => true, "pesan" => "Bookmark dihapus"];
} else {
  $arr = ["sukses" => false, "pesan" => "Gagal menghapus bookmark"];
}
echo json_encode($arr);
$stmt->close();
$conn->close();
?>
