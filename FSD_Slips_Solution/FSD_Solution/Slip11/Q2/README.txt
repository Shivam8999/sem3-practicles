================================================================================
SPPU M.Sc. (Computer Science) Sem-III | FSD-II Practical Exam Solution
Slip No  : 11  |  Question: Q2  |  Marks: 15
================================================================================
QUESTION:
Create Angular 13 application that print the name of students who play basketball using filter and map method.

BLOG REFERENCE:
FSD-II slip11 Create Angular 13 application that print the name of students who play basketball using filter and map method.
URL: https://pratibharupali.blogspot.com/2026/09/fsd-ii-slip11-create-angular-13.html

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

  ng new basketball-app --routing=false --style=css
  cd basketball-app

--------------------------------------------------------------------------------
STEP 2: COPY THE CODE FILES INTO YOUR PROJECT
--------------------------------------------------------------------------------
The 'basketball-app' folder next to this README.txt contains ONLY the files you
need to create or edit (without node_modules or boilerplate).

Quick way: Copy the entire contents of the code folder below into your
newly created 'basketball-app' project and choose 'Replace files in destination'.

Files to create / edit:
  1. Copy / Replace existing file at:
       Source (in this folder): basketball-app\src\app\app.component.ts
       Target (in your project): <your-location>\basketball-app\src\app\app.component.ts
  2. Copy / Replace existing file at:
       Source (in this folder): basketball-app\src\app\app.component.html
       Target (in your project): <your-location>\basketball-app\src\app\app.component.html

--------------------------------------------------------------------------------
STEP 3: HOW TO RUN & VERIFY OUTPUT
--------------------------------------------------------------------------------
Inside the 'basketball-app' directory, run:

  ng serve -o

Expected Output:
  1. Browser opens at http://localhost:4200/
  2. Displays heading 'Students Who Play Basketball' and bullet list: Sneha, Priya, Akshay.
================================================================================
