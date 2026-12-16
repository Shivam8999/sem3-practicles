================================================================================
SPPU M.Sc. (Computer Science) Sem-III | FSD-II Practical Exam Solution
Slip No  : 2  |  Question: Q2  |  Marks: 15
================================================================================
QUESTION:
Create a simple Angular 13 application that fetches data from an API using HttpClient. Implement an Observable to fetch data from an API endpoint.

BLOG REFERENCE:
FSD-II Practical Assignment 1 (HttpClient Observable student data)
URL: https://pratibharupali.blogspot.com/2024/10/fsd-ii-assignment-1.html

--------------------------------------------------------------------------------
PREREQUISITES (One-Time Setup)
--------------------------------------------------------------------------------
1. Node.js (v16/v18/v20 LTS) installed.
2. Angular 13 CLI installed globally:  npm install -g @angular/cli@13
(See 00_PREREQUISITES_SETUP.txt in the root FSD_Solution folder for help.)

--------------------------------------------------------------------------------
STEP 1: CREATE THE PROJECT & INSTALL REQUIRED PACKAGES
--------------------------------------------------------------------------------
Open Terminal (PowerShell or Command Prompt) in the folder where you want
to create the project, then run these commands one by one:

  ng new httpclient-student --routing=true --style=css
  cd httpclient-student
  npm install angular-in-memory-web-api@0.11.0 --legacy-peer-deps
  ng generate service studentdata
  # Note: Blog uses 'ng new student'; if prompted choose Routing = Yes, Stylesheet = CSS.

--------------------------------------------------------------------------------
STEP 2: COPY THE CODE FILES INTO YOUR PROJECT
--------------------------------------------------------------------------------
The 'httpclient-student' folder next to this README.txt contains ONLY the files you
need to create or edit (without node_modules or boilerplate).

Quick way: Copy the entire contents of the code folder below into your
newly created 'httpclient-student' project and choose 'Replace files in destination'.

Files to create / edit:
  1. Copy / Create new file at:
       Source (in this folder): httpclient-student\src\app\in-memory-data.service.ts
       Target (in your project): <your-location>\httpclient-student\src\app\in-memory-data.service.ts
  2. Copy / Replace existing file at:
       Source (in this folder): httpclient-student\src\app\studentdata.service.ts
       Target (in your project): <your-location>\httpclient-student\src\app\studentdata.service.ts
  3. Copy / Replace existing file at:
       Source (in this folder): httpclient-student\src\app\app.component.ts
       Target (in your project): <your-location>\httpclient-student\src\app\app.component.ts
  4. Copy / Replace existing file at:
       Source (in this folder): httpclient-student\src\app\app.component.html
       Target (in your project): <your-location>\httpclient-student\src\app\app.component.html
  5. Copy / Replace existing file at:
       Source (in this folder): httpclient-student\src\app\app.module.ts
       Target (in your project): <your-location>\httpclient-student\src\app\app.module.ts

--------------------------------------------------------------------------------
STEP 3: HOW TO RUN & VERIFY OUTPUT
--------------------------------------------------------------------------------
Inside the 'httpclient-student' directory, run:

  ng serve -o

Expected Output:
  1. Browser opens at http://localhost:4200/
  2. Displays heading 'Heroes' and Grade 'A' students in uppercase:
     11 KALE SWAPNIL, 12 GAIKWAD SANJAY, 14 PAWAR KARTIK, 16 RAVI SHARMA
  3. Open Browser DevTools (F12 -> Console) to see 'Raw Data:' and 'Transformed Data:' logs.
================================================================================
