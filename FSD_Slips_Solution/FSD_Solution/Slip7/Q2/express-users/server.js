const express = require('express');

const app = express();
const port = 3000;

// Middleware to parse JSON data
app.use(express.json());

// In-memory user data
let users = [];

// ------------------------------------
// CREATE - Add a new user
// ------------------------------------
app.post('/users', (req, res) => {

    // Get user data from request body
    const { name, email } = req.body;

    // Validate input
    if (!name || !email) {
        return res.status(400).json({
            message: 'Name and email are required.'
        });
    }

    // Create new user
    const newUser = {
        id: users.length + 1,
        name: name,
        email: email
    };

    // Add user to array
    users.push(newUser);

    // Send response
    res.status(201).json({
        message: 'User created successfully',
        user: newUser
    });
});

// ------------------------------------
// READ - Get all users
// ------------------------------------
app.get('/users', (req, res) => {

    res.status(200).json(users);

});

// ------------------------------------
// Start the server
// ------------------------------------
app.listen(port, () => {

    console.log(`Server is running on http://localhost:${port}`);

});
