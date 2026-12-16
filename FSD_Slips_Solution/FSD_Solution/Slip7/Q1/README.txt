================================================================================
SPPU M.Sc. (Computer Science) Sem-III | FSD-II Practical Exam Solution
Slip No  : 7  |  Question: Q1  |  Marks: 15
================================================================================
QUESTION:
Create a Node.js application that reads data from multiple files asynchronously using promises and async/await.

BLOG REFERENCE:
FSD-II Slip Create a Node.js application that reads data from multiple files asynchronously using promises and async/await .
URL: https://pratibharupali.blogspot.com/2026/09/fsd-ii-slip-create-nodejs-application.html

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

  mkdir async-file-reader
  cd async-file-reader
  npm init -y

--------------------------------------------------------------------------------
STEP 2: COPY THE CODE FILES INTO YOUR PROJECT
--------------------------------------------------------------------------------
The 'async-file-reader' folder next to this README.txt contains ONLY the files you
need to create or edit (without node_modules or boilerplate).

Quick way: Copy the entire contents of the code folder below into your
newly created 'async-file-reader' project and choose 'Replace files in destination'.

Files to create / edit:
  1. Copy / Create new file at:
       Source (in this folder): async-file-reader\file1.txt
       Target (in your project): <your-location>\async-file-reader\file1.txt
  2. Copy / Create new file at:
       Source (in this folder): async-file-reader\file2.txt
       Target (in your project): <your-location>\async-file-reader\file2.txt
  3. Copy / Create new file at:
       Source (in this folder): async-file-reader\file3.txt
       Target (in your project): <your-location>\async-file-reader\file3.txt
  4. Copy / Create new file at:
       Source (in this folder): async-file-reader\app.js
       Target (in your project): <your-location>\async-file-reader\app.js

--------------------------------------------------------------------------------
STEP 3: HOW TO RUN & VERIFY OUTPUT
--------------------------------------------------------------------------------
Inside the 'async-file-reader' directory, run:

  node app.js

Expected Output:
  Terminal prints:
  File 1 Data: Hello, this is File 1.
  File 2 Data: Hello, this is File 2.
  File 3 Data: Hello, this is File 3.
================================================================================
