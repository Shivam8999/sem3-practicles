================================================================================
SPPU M.Sc. (Computer Science) Sem-III | FSD-II Practical Exam Solution
Slip No  : 15  |  Question: Q1  |  Marks: 15
================================================================================
QUESTION:
Find an emp with a Salary greater than 25000 in the array. (Using find by id method)

BLOG REFERENCE:
FSD-II slip15 Find an employee with a salary greater than 25000 in the array using find() method
URL: https://pratibharupali.blogspot.com/2026/09/fsd-ii-slip15-find-employee-with-salary.html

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

  ng new employee-salary-find --routing=false --style=css
  cd employee-salary-find

--------------------------------------------------------------------------------
STEP 2: COPY THE CODE FILES INTO YOUR PROJECT
--------------------------------------------------------------------------------
The 'employee-salary-find' folder next to this README.txt contains ONLY the files you
need to create or edit (without node_modules or boilerplate).

Quick way: Copy the entire contents of the code folder below into your
newly created 'employee-salary-find' project and choose 'Replace files in destination'.

Files to create / edit:
  1. Copy / Replace existing file at:
       Source (in this folder): employee-salary-find\src\app\app.component.ts
       Target (in your project): <your-location>\employee-salary-find\src\app\app.component.ts
  2. Copy / Replace existing file at:
       Source (in this folder): employee-salary-find\src\app\app.component.html
       Target (in your project): <your-location>\employee-salary-find\src\app\app.component.html

--------------------------------------------------------------------------------
STEP 3: HOW TO RUN & VERIFY OUTPUT
--------------------------------------------------------------------------------
Inside the 'employee-salary-find' directory, run:

  ng serve -o

Expected Output:
  1. Browser opens at http://localhost:4200/
  2. Displays heading 'Employee with Salary Greater Than 25000' and ID: 102, Name: Sneha, Salary: 30000.
================================================================================
