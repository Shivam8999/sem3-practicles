const net = require('net');

// Connect to the server
const client = net.createConnection({ port: 3000 }, () => {
    console.log('Connected to server');
    client.write('Hello from Client 2..........!');
});

// Receive data from the server
client.on('data', (data) => {
    console.log(`Server says: ${data}`);
    client.end(); // Disconnect after receiving response
});

// Handle client disconnection
client.on('end', () => {
    console.log('Disconnected from server');
});
