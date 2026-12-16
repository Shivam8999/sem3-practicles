================================================================================
SPPU M.Sc. (Computer Science) Sem-III | FSD-II Practical Exam Solution
Slip No  : 6  |  Question: Q1  |  Marks: 15
================================================================================
QUESTION:
Develop an Express.js application that defines routes for Create and Read operations on a resource (products).

BLOG REFERENCE:
Slip 6 : Q.1) Develop an Express.js application that defines routes for Create and Read operations on a resource (products).
URL: https://pratibharupali.blogspot.com/2026/09/slip-6-q1-develop-expressjs-application.html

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

  mkdir express-products
  cd express-products
  npm init -y
  npm install express

--------------------------------------------------------------------------------
STEP 2: COPY THE CODE FILES INTO YOUR PROJECT
--------------------------------------------------------------------------------
The 'express-products' folder next to this README.txt contains ONLY the files you
need to create or edit (without node_modules or boilerplate).

Quick way: Copy the entire contents of the code folder below into your
newly created 'express-products' project and choose 'Replace files in destination'.

Files to create / edit:
  1. Copy / Create new file at:
       Source (in this folder): express-products\server.js
       Target (in your project): <your-location>\express-products\server.js

--------------------------------------------------------------------------------
STEP 3: HOW TO RUN & VERIFY OUTPUT
--------------------------------------------------------------------------------
Inside the 'express-products' directory, run:

  node server.js

  # Open a SECOND terminal to test (PowerShell):
  Invoke-RestMethod -Uri "http://localhost:3000/products" -Method Post -ContentType "application/json" -Body '{"name":"Laptop","price":50000}'
  Invoke-RestMethod -Uri "http://localhost:3000/products" -Method Get

Expected Output:
  Server prints: Server is running on http://localhost:3000
  POST /products returns: {"message":"Product created successfully","product":{"id":1,"name":"Laptop","price":50000}}
  GET /products returns: [{"id":1,"name":"Laptop","price":50000}]
================================================================================
