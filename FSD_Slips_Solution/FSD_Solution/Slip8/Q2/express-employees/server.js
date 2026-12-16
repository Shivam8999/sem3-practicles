const express = require('express');

const app = express();
const port = 3000;

// Middleware to parse JSON data
app.use(express.json());

// In-memory employee data
let employees = [];

// ------------------------------------
// CREATE - Add a new employee
// ------------------------------------
app.post('/employees', (req, res) => {

    // Get employee data from request body
    const { name, salary } = req.body;

    // Validate input
    if (!name || !salary) {
        return res.status(400).json({
            message: 'Name and salary are required.'
        });
    }

    // Create new employee
    const newEmployee = {
        id: employees.length + 1,
        name: name,
        salary: salary
    };

    // Add employee to array
    employees.push(newEmployee);

    // Send response
    res.status(201).json({
        message: 'Employee created successfully',
        employee: newEmployee
    });
});

// ------------------------------------
// UPDATE - Update an employee
// ------------------------------------
app.put('/employees/:id', (req, res) => {

    const id = parseInt(req.params.id);
    const employee = employees.find(e => e.id === id);

    if (!employee) {
        return res.status(404).json({
            message: 'Employee not found.'
        });
    }

    const { name, salary } = req.body;
    if (name) employee.name = name;
    if (salary) employee.salary = salary;

    res.status(200).json({
        message: 'Employee updated successfully',
        employee: employee
    });
});

// ------------------------------------
// READ - Get all employees
// ------------------------------------
app.get('/employees', (req, res) => {

    res.status(200).json(employees);

});

// ------------------------------------
// Start the server
// ------------------------------------
app.listen(port, () => {

    console.log(`Server is running on http://localhost:${port}`);

});
