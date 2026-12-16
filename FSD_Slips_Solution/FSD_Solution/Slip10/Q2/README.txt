================================================================================
SPPU M.Sc. (Computer Science) Sem-III | FSD-II Practical Exam Solution
Slip No  : 10  |  Question: Q2  |  Marks: 15
================================================================================
QUESTION:
Extend the previous Express.js application to include middleware for parsing request bodies (e.g., JSON, form data) and validating input data. Send appropriate JSON responses for success and error cases.

BLOG REFERENCE:
FSD-II slip 2 Express.js application to include middleware for parsing request bodies (e.g., JSON, form data) and validating input data.
URL: https://pratibharupali.blogspot.com/2024/10/fsd-ii-practical-assignment-13.html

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

  mkdir express-middleware-extend
  cd express-middleware-extend
  npm init -y
  npm install express express-validator

--------------------------------------------------------------------------------
STEP 2: COPY THE CODE FILES INTO YOUR PROJECT
--------------------------------------------------------------------------------
The 'express-middleware-extend' folder next to this README.txt contains ONLY the files you
need to create or edit (without node_modules or boilerplate).

Quick way: Copy the entire contents of the code folder below into your
newly created 'express-middleware-extend' project and choose 'Replace files in destination'.

Files to create / edit:
  1. Copy / Create new file at:
       Source (in this folder): express-middleware-extend\server.js
       Target (in your project): <your-location>\express-middleware-extend\server.js

--------------------------------------------------------------------------------
STEP 3: HOW TO RUN & VERIFY OUTPUT
--------------------------------------------------------------------------------
Inside the 'express-middleware-extend' directory, run:

  node server.js

  # Open a SECOND terminal to test (PowerShell):
  Invoke-RestMethod -Uri "http://localhost:3000/submit" -Method Post -ContentType "application/json" -Body '{"username":"testuser","email":"test@example.com"}'

Expected Output:
  Server prints: Server is running at http://localhost:3000
  Valid request returns: {"success":true,"message":"Data received successfully!","data":{"username":"testuser","email":"test@example.com"}}
  Invalid request returns HTTP 400 with {"success":false,"errors":[...]}
================================================================================
