<?php
require_once "koneksi.php";

$bulan = [
  1 => "Januari",
  2 => "Februari",
  3 => "Maret",
  4 => "April",
  5 => "Mei",
  6 => "Juni",
  7 => "Juli",
  8 => "Agustus",
  9 => "September",
  10 => "Oktober",
  11 => "November",
  12 => "Desember"
];

$sql = "SELECT e.* FROM events e JOIN bookmark b ON e.id = b.event_id ORDER BY b.id DESC";
$result = $conn->query($sql);
$data = array();
if ($result->num_rows > 0) {
    while ($row = $result->fetch_assoc()) {
        $t = strtotime($row["tanggal"]);
        $row["tanggal"] = date("d", $t) . " " . $bulan[date("n", $t)] . " " . date("Y", $t);
        $data[] = $row;
    }
}
echo json_encode($data);
$conn->close();
?>
