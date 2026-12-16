const express = require('express');

const app = express();
const port = 3000;

// Middleware to parse JSON data
app.use(express.json());

// In-memory product data
let products = [];

// ------------------------------------
// CREATE - Add a new product
// ------------------------------------
app.post('/products', (req, res) => {

    // Get product data from request body
    const { name, price } = req.body;

    // Validate input
    if (!name || !price) {
        return res.status(400).json({
            message: 'Name and price are required.'
        });
    }

    // Create new product
    const newProduct = {
        id: products.length + 1,
        name: name,
        price: price
    };

    // Add product to array
    products.push(newProduct);

    // Send response
    res.status(201).json({
        message: 'Product created successfully',
        product: newProduct
    });
});

// ------------------------------------
// READ - Get all products
// ------------------------------------
app.get('/products', (req, res) => {

    res.status(200).json(products);

});

// ------------------------------------
// Start the server
// ------------------------------------
app.listen(port, () => {

    console.log(`Server is running on http://localhost:${port}`);

});
