================================================================================
SPPU M.Sc. (Computer Science) Sem-III | FSD-II Practical Exam Solution
Slip No  : 4  |  Question: Q1  |  Marks: 15
================================================================================
QUESTION:
Fetch the details using *ngFor in Angular 13.

BLOG REFERENCE:
Using angular js display the 10 student details in Table format (using ng-repeat directive use Array to store data)
URL: https://pratibharupali.blogspot.com/2026/02/using-angular-js-display-10-student.html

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

  ng new student-details --routing=false --style=css
  cd student-details

--------------------------------------------------------------------------------
STEP 2: COPY THE CODE FILES INTO YOUR PROJECT
--------------------------------------------------------------------------------
The 'student-details' folder next to this README.txt contains ONLY the files you
need to create or edit (without node_modules or boilerplate).

Quick way: Copy the entire contents of the code folder below into your
newly created 'student-details' project and choose 'Replace files in destination'.

Files to create / edit:
  1. Copy / Replace existing file at:
       Source (in this folder): student-details\src\app\app.component.ts
       Target (in your project): <your-location>\student-details\src\app\app.component.ts
  2. Copy / Replace existing file at:
       Source (in this folder): student-details\src\app\app.component.html
       Target (in your project): <your-location>\student-details\src\app\app.component.html

--------------------------------------------------------------------------------
STEP 3: HOW TO RUN & VERIFY OUTPUT
--------------------------------------------------------------------------------
Inside the 'student-details' directory, run:

  ng serve -o

Expected Output:
  1. Browser opens at http://localhost:4200/
  2. Displays heading 'Student data' and a bordered table with columns ID, Name, Course, Marks.
================================================================================
