================================================================================
SPPU M.Sc. (Computer Science) Sem-III | FSD-II Practical Exam Solution
Slip No  : 14  |  Question: Q2  |  Marks: 15
================================================================================
QUESTION:
Develop an Express.js application that defines routes for Create, Update operations on a resource (Employee).

BLOG REFERENCE:
Slip 6 Q.1 pattern adapted from products to Employee resource (POST /employees, PUT /employees/:id, GET /employees)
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

  mkdir express-employees
  cd express-employees
  npm init -y
  npm install express

--------------------------------------------------------------------------------
STEP 2: COPY THE CODE FILES INTO YOUR PROJECT
--------------------------------------------------------------------------------
The 'express-employees' folder next to this README.txt contains ONLY the files you
need to create or edit (without node_modules or boilerplate).

Quick way: Copy the entire contents of the code folder below into your
newly created 'express-employees' project and choose 'Replace files in destination'.

Files to create / edit:
  1. Copy / Create new file at:
       Source (in this folder): express-employees\server.js
       Target (in your project): <your-location>\express-employees\server.js

--------------------------------------------------------------------------------
STEP 3: HOW TO RUN & VERIFY OUTPUT
--------------------------------------------------------------------------------
Inside the 'express-employees' directory, run:

  node server.js

  # Open a SECOND terminal to test (PowerShell):
  Invoke-RestMethod -Uri "http://localhost:3000/employees" -Method Post -ContentType "application/json" -Body '{"name":"Manish","salary":78000}'
  Invoke-RestMethod -Uri "http://localhost:3000/employees/1" -Method Put -ContentType "application/json" -Body '{"salary":82000}'

Expected Output:
  Server prints: Server is running on http://localhost:3000
  POST /employees returns: {"message":"Employee created successfully","employee":{"id":1,"name":"Manish","salary":78000}}
  PUT /employees/1 returns: {"message":"Employee updated successfully","employee":{"id":1,"name":"Manish","salary":82000}}
================================================================================
