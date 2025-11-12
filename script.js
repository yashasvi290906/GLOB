// Load all movies
function loadMovies() {
  fetch("get_movies.php")
    .then(res => res.json())
    .then(data => {
      const container = document.getElementById("movieList");
      container.innerHTML = data.map(m => `
        <div class="movie">
          <h3>${m.title}</h3>
          <p>${m.genre} (${m.year})</p>
          <p>⭐ ${m.rating}</p>
        </div>
      `).join('');
    });
}

loadMovies();

// Add new movie
document.getElementById("addMovieForm").addEventListener("submit", e => {
  e.preventDefault();
  const formData = new FormData(e.target);

  fetch("add_movie.php", {
    method: "POST",
    body: formData
  })
  .then(res => res.text())
  .then(response => {
    if (response.trim() === "success") {
      alert("Movie added!");
      loadMovies();
      e.target.reset();
    } else {
      alert("Error adding movie.");
    }
  });
});
