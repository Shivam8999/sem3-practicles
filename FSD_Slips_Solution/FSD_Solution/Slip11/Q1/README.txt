================================================================================
SPPU M.Sc. (Computer Science) Sem-III | FSD-II Practical Exam Solution
Slip No  : 11  |  Question: Q1  |  Marks: 15
================================================================================
QUESTION:
Develop an Express.js application that defines routes for Create operations on a resource (Movie).

BLOG REFERENCE:
Slip 6 Q.1 pattern adapted from products to Movie resource (POST /movies, GET /movies)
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

  mkdir express-movies
  cd express-movies
  npm init -y
  npm install express

--------------------------------------------------------------------------------
STEP 2: COPY THE CODE FILES INTO YOUR PROJECT
--------------------------------------------------------------------------------
The 'express-movies' folder next to this README.txt contains ONLY the files you
need to create or edit (without node_modules or boilerplate).

Quick way: Copy the entire contents of the code folder below into your
newly created 'express-movies' project and choose 'Replace files in destination'.

Files to create / edit:
  1. Copy / Create new file at:
       Source (in this folder): express-movies\server.js
       Target (in your project): <your-location>\express-movies\server.js

--------------------------------------------------------------------------------
STEP 3: HOW TO RUN & VERIFY OUTPUT
--------------------------------------------------------------------------------
Inside the 'express-movies' directory, run:

  node server.js

  # Open a SECOND terminal to test (PowerShell):
  Invoke-RestMethod -Uri "http://localhost:3000/movies" -Method Post -ContentType "application/json" -Body '{"title":"Inception","director":"Nolan"}'
  Invoke-RestMethod -Uri "http://localhost:3000/movies" -Method Get

Expected Output:
  Server prints: Server is running on http://localhost:3000
  POST /movies returns: {"message":"Movie created successfully","movie":{"id":1,"title":"Inception","director":"Nolan"}}
================================================================================
