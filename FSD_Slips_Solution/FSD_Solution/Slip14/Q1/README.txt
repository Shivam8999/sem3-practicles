================================================================================
SPPU M.Sc. (Computer Science) Sem-III | FSD-II Practical Exam Solution
Slip No  : 14  |  Question: Q1  |  Marks: 15
================================================================================
QUESTION:
Create Angular 13 application that print the name of students who got 85% using filter and map method.

BLOG REFERENCE:
FSD-II slip 14(Student_angular)Slip
URL: https://pratibharupali.blogspot.com/2025/09/fsd-ii-studentangularslip.html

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

  ng new students-85-percent --routing=false --style=css
  cd students-85-percent

--------------------------------------------------------------------------------
STEP 2: COPY THE CODE FILES INTO YOUR PROJECT
--------------------------------------------------------------------------------
The 'students-85-percent' folder next to this README.txt contains ONLY the files you
need to create or edit (without node_modules or boilerplate).

Quick way: Copy the entire contents of the code folder below into your
newly created 'students-85-percent' project and choose 'Replace files in destination'.

Files to create / edit:
  1. Copy / Replace existing file at:
       Source (in this folder): students-85-percent\src\app\app.component.ts
       Target (in your project): <your-location>\students-85-percent\src\app\app.component.ts
  2. Copy / Replace existing file at:
       Source (in this folder): students-85-percent\src\app\app.component.html
       Target (in your project): <your-location>\students-85-percent\src\app\app.component.html

--------------------------------------------------------------------------------
STEP 3: HOW TO RUN & VERIFY OUTPUT
--------------------------------------------------------------------------------
Inside the 'students-85-percent' directory, run:

  ng serve -o

Expected Output:
  1. Browser opens at http://localhost:4200/
  2. Displays heading 'Students who got 85%' and bullet list: Sunil, Mona.
================================================================================
