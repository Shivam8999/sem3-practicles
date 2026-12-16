const express = require('express');

const app = express();
const port = 3000;

// Middleware to parse JSON data
app.use(express.json());

// In-memory movie data
let movies = [];

// ------------------------------------
// CREATE - Add a new movie
// ------------------------------------
app.post('/movies', (req, res) => {

    // Get movie data from request body
    const { title, director } = req.body;

    // Validate input
    if (!title || !director) {
        return res.status(400).json({
            message: 'Title and director are required.'
        });
    }

    // Create new movie
    const newMovie = {
        id: movies.length + 1,
        title: title,
        director: director
    };

    // Add movie to array
    movies.push(newMovie);

    // Send response
    res.status(201).json({
        message: 'Movie created successfully',
        movie: newMovie
    });
});

// ------------------------------------
// READ - Get all movies
// ------------------------------------
app.get('/movies', (req, res) => {

    res.status(200).json(movies);

});

// ------------------------------------
// Start the server
// ------------------------------------
app.listen(port, () => {

    console.log(`Server is running on http://localhost:${port}`);

});
