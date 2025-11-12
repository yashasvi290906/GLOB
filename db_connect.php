<?php
$host = "localhost";
$user = "root";
$pass = "";
$db = "movie_system";

$conn = new mysqli($servername, $username, $password, $dbname);

if ($conn->connect_error) {
  die("Connection failed: " . $conn->connect_error);
}
?>
