<?php
header("Content-Type: application/json; charset=utf-8");
mysqli_report(MYSQLI_REPORT_ERROR | MYSQLI_REPORT_STRICT);

$conn = mysqli_init();
$conn->options(MYSQLI_OPT_INT_AND_FLOAT_NATIVE, 1);
$conn->real_connect("localhost", "root", "", "campushub");
$conn->set_charset("utf8mb4");

function siapkanEvent(array $rows): array {
    $bulan = [1 => "Jan", "Feb", "Mar", "Apr", "Mei", "Jun", "Jul", "Agu", "Sep", "Okt", "Nov", "Des"];
    foreach ($rows as &$r) {
        $t = strtotime($r["tanggal"]);
        $r["tanggal"] = date("d", $t) . " " . $bulan[(int) date("n", $t)] . " " . date("Y", $t);
    }
    return $rows;
}
