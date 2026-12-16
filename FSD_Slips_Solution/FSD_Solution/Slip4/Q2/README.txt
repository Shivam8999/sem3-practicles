================================================================================
SPPU M.Sc. (Computer Science) Sem-III | FSD-II Practical Exam Solution
Slip No  : 4  |  Question: Q2  |  Marks: 15
================================================================================
QUESTION:
Express.js application to include middleware for parsing request bodies (e.g., JSON, form data) and validating input data.

BLOG REFERENCE:
slip 4 Q.2) Express.js application to include middleware for parsing request bodies (e.g., JSON, form data) and validating input data.
URL: https://pratibharupali.blogspot.com/2026/09/slip-4-q2-expressjs-application-to.html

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

  mkdir express-middleware-validation
  cd express-middleware-validation
  npm init -y
  npm install express body-parser express-validator

--------------------------------------------------------------------------------
STEP 2: COPY THE CODE FILES INTO YOUR PROJECT
--------------------------------------------------------------------------------
The 'express-middleware-validation' folder next to this README.txt contains ONLY the files you
need to create or edit (without node_modules or boilerplate).

Quick way: Copy the entire contents of the code folder below into your
newly created 'express-middleware-validation' project and choose 'Replace files in destination'.

Files to create / edit:
  1. Copy / Create new file at:
       Source (in this folder): express-middleware-validation\server.js
       Target (in your project): <your-location>\express-middleware-validation\server.js

--------------------------------------------------------------------------------
STEP 3: HOW TO RUN & VERIFY OUTPUT
--------------------------------------------------------------------------------
Inside the 'express-middleware-validation' directory, run:

  node server.js

  # Open a SECOND terminal to test:
  # PowerShell:
  Invoke-RestMethod -Uri "http://localhost:3000/submit" -Method Post -ContentType "application/json" -Body '{"name":"Anush","email":"anush@example.com","age":22}'

Expected Output:
  Server prints: Server is running at http://localhost:3000
  Valid request returns HTTP 200 JSON: {"message":"Data received successfully","data":{"name":"Anush","email":"anush@example.com","age":22}}
  Invalid request (e.g., age < 18 or invalid email) returns HTTP 400 JSON with validation errors array.
================================================================================
