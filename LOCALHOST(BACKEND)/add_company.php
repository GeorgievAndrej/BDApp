<?php
header("Content-Type: application/json");
include "db_connect.php";

$name      = isset($_POST['name']) ? mysqli_real_escape_string($conn, $_POST['name']) : '';
$address   = isset($_POST['address']) ? mysqli_real_escape_string($conn, $_POST['address']) : '';
$latitude  = isset($_POST['latitude']) ? floatval($_POST['latitude']) : 0;
$longitude = isset($_POST['longitude']) ? floatval($_POST['longitude']) : 0;
$email     = isset($_POST['email']) ? mysqli_real_escape_string($conn, $_POST['email']) : '';
$telephone = isset($_POST['telephone']) ? mysqli_real_escape_string($conn, $_POST['telephone']) : '';
$website   = isset($_POST['website']) ? mysqli_real_escape_string($conn, $_POST['website']) : '';
$cat_ind   = isset($_POST['category_industry']) ? intval($_POST['category_industry']) : 0;
$cat_fun   = isset($_POST['category_fun']) ? intval($_POST['category_fun']) : 0;
$cat_edu   = isset($_POST['category_education']) ? intval($_POST['category_education']) : 0;
$cat_ser   = isset($_POST['category_services']) ? intval($_POST['category_services']) : 0;

$sql = "INSERT INTO companies 
        (name, address, latitude, longitude, email, telephone, website, 
         category_industry, category_fun, category_education, category_services)
        VALUES 
        ('$name', '$address', $latitude, $longitude, '$email', '$telephone', '$website',
         $cat_ind, $cat_fun, $cat_edu, $cat_ser)";

if (mysqli_query($conn, $sql)) {
    echo json_encode(["success" => true, "message" => "Company added!"]);
} else {
    echo json_encode(["success" => false, "error" => mysqli_error($conn)]);
}

mysqli_close($conn);
?>