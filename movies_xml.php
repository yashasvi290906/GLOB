<?php
include 'db_connect.php';
header('Content-Type: text/xml');

echo "<?xml version='1.0' encoding='UTF-8'?>";
echo "<?xml-stylesheet type='text/xsl' href='movies.xsl'?>";
echo "<movies>";

$result = $conn->query("SELECT * FROM movies");
while($row = $result->fetch_assoc()) {
  echo "<movie>";
  echo "<title>" . htmlspecialchars($row['title']) . "</title>";
  echo "<genre>" . htmlspecialchars($row['genre']) . "</genre>";
  echo "<rating>" . $row['rating'] . "</rating>";
  echo "<year>" . $row['year'] . "</year>";
  echo "</movie>";
}
echo "</movies>";
?>
