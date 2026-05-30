<?php
header("Content-Type: application/json");
include "db_connect.php";

$category = isset($_GET['category']) ? $_GET['category'] : '';

$allowed = ['category_industry', 'category_fun', 'category_education', 'category_services'];

if (!in_array($category, $allowed)) {
    echo json_encode(["error" => "Invalid category"]);
    exit;
}

$sql = "SELECT * FROM companies WHERE $category = 1";
$result = mysqli_query($conn, $sql);

$companies = [];
while ($row = mysqli_fetch_assoc($result)) {
    $companies[] = $row;
}

echo json_encode($companies);
mysqli_close($conn);
?>