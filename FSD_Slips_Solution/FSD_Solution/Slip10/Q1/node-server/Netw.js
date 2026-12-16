const net = require('net');

// Create the server
const server = net.createServer((socket) => {
    console.log('Client connected');

    // Handle incoming data from the client
    socket.on('data', (data) => {
        console.log(`Client says: ${data}`);
        socket.write(`Server received: ${data}`);
    });

    // Handle client disconnection
    socket.on('end', () => {
        console.log('Client disconnected');
    });

    // Handle errors
    socket.on('error', (err) => {
        console.log(`Error: ${err.message}`);
    });
});

// Server listens on port 3000
server.listen(3000, () => {
    console.log('Server is listening on port 3000');
});
