const fs = require("fs").promises;

// Function to read multiple files
async function readMultipleFiles() {
    try {
        // Create promises for reading files
        const file1 = fs.readFile("file1.txt", "utf8");
        const file2 = fs.readFile("file2.txt", "utf8");
        const file3 = fs.readFile("file3.txt", "utf8");

        // Wait for all promises to complete
        const data = await Promise.all([file1, file2, file3]);

        // Display the contents
        console.log("File 1 Data:", data[0]);
        console.log("File 2 Data:", data[1]);
        console.log("File 3 Data:", data[2]);

    } catch (error) {
        console.log("Error reading files:", error);
    }
}

// Call the function
readMultipleFiles();
