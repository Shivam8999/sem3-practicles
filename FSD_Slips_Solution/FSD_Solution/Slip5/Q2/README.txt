================================================================================
SPPU M.Sc. (Computer Science) Sem-III | FSD-II Practical Exam Solution
Slip No  : 5  |  Question: Q2  |  Marks: 15
================================================================================
QUESTION:
Implement a simple server using Node.js.

BLOG REFERENCE:
FSD-II Practical Assignment-9 (Node.js Server handling multiple client connections concurrently)
URL: https://pratibharupali.blogspot.com/2024/10/fsd-ii-practical-assignment-9.html

--------------------------------------------------------------------------------
PREREQUISITES (One-Time Setup)
--------------------------------------------------------------------------------
1. Node.js (v16/v18/v20 LTS) installed.
(See 00_PREREQUISITES_SETUP.txt in the root FSD_Solution folder for help.)

--------------------------------------------------------------------------------
STEP 1: CREATE THE PROJECT & INSTALL REQUIRED PACKAGES
--------------------------------------------------------------------------------
Open Terminal (PowerShell or Command Prompt) in the folder where you want
to create the project, then run these commands one by one:

  mkdir node-simple-server
  cd node-simple-server
  npm init -y

--------------------------------------------------------------------------------
STEP 2: COPY THE CODE FILES INTO YOUR PROJECT
--------------------------------------------------------------------------------
The 'node-simple-server' folder next to this README.txt contains ONLY the files you
need to create or edit (without node_modules or boilerplate).

Quick way: Copy the entire contents of the code folder below into your
newly created 'node-simple-server' project and choose 'Replace files in destination'.

Files to create / edit:
  1. Copy / Create new file at:
       Source (in this folder): node-simple-server\Netw.js
       Target (in your project): <your-location>\node-simple-server\Netw.js
  2. Copy / Create new file at:
       Source (in this folder): node-simple-server\C1.js
       Target (in your project): <your-location>\node-simple-server\C1.js
  3. Copy / Create new file at:
       Source (in this folder): node-simple-server\c2.js
       Target (in your project): <your-location>\node-simple-server\c2.js

--------------------------------------------------------------------------------
STEP 3: HOW TO RUN & VERIFY OUTPUT
--------------------------------------------------------------------------------
Inside the 'node-simple-server' directory, run:

  # Terminal 1 (start server):
  node Netw.js

  # Terminal 2 (run clients):
  node C1.js
  node c2.js

Expected Output:
  Terminal 1 (Netw.js): Server is listening on port 3000 -> Client connected -> Client says: Hello from Client! -> Client disconnected
  Terminal 2 (C1.js): Connected to server -> Server says: Server received: Hello from Client! -> Disconnected from server
  Terminal 2 (c2.js): Connected to server -> Server says: Server received: Hello from Client 2..........! -> Disconnected from server
================================================================================
