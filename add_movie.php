<?php
include 'db_connect.php';

if ($_SERVER["REQUEST_METHOD"] == "POST") {
  $title = $_POST['title'];
  $genre = $_POST['genre'];
  $rating = $_POST['rating'];
  $year = $_POST['year'];

  $stmt = $conn->prepare("INSERT INTO movies (title, genre, rating, year) VALUES (?, ?, ?, ?)");
  $stmt->bind_param("ssdi", $title, $genre, $rating, $year);

  if ($stmt->execute()) {
    echo "success";
  } else {
    echo "error";
  }
  $stmt->close();
}
$conn->close();
?>
