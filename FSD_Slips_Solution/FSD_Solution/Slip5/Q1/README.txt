================================================================================
SPPU M.Sc. (Computer Science) Sem-III | FSD-II Practical Exam Solution
Slip No  : 5  |  Question: Q1  |  Marks: 15
================================================================================
QUESTION:
Create a simple Angular 13 component that takes input data and displays it.

BLOG REFERENCE:
Slip solution angular framework 13(FSD-II) - Section 4: Input Component (@Input userName, userEmail)
URL: https://pratibharupali.blogspot.com/2025/10/slip-solution-angular-framework-13fsd-ii.html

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

  ng new input-component-app --routing=false --style=css
  cd input-component-app
  ng g c user

--------------------------------------------------------------------------------
STEP 2: COPY THE CODE FILES INTO YOUR PROJECT
--------------------------------------------------------------------------------
The 'input-component-app' folder next to this README.txt contains ONLY the files you
need to create or edit (without node_modules or boilerplate).

Quick way: Copy the entire contents of the code folder below into your
newly created 'input-component-app' project and choose 'Replace files in destination'.

Files to create / edit:
  1. Copy / Replace existing file at:
       Source (in this folder): input-component-app\src\app\user\user.component.ts
       Target (in your project): <your-location>\input-component-app\src\app\user\user.component.ts
  2. Copy / Replace existing file at:
       Source (in this folder): input-component-app\src\app\user\user.component.html
       Target (in your project): <your-location>\input-component-app\src\app\user\user.component.html
  3. Copy / Replace existing file at:
       Source (in this folder): input-component-app\src\app\app.component.ts
       Target (in your project): <your-location>\input-component-app\src\app\app.component.ts
  4. Copy / Replace existing file at:
       Source (in this folder): input-component-app\src\app\app.component.html
       Target (in your project): <your-location>\input-component-app\src\app\app.component.html

--------------------------------------------------------------------------------
STEP 3: HOW TO RUN & VERIFY OUTPUT
--------------------------------------------------------------------------------
Inside the 'input-component-app' directory, run:

  ng serve -o

Expected Output:
  1. Browser opens at http://localhost:4200/
  2. Displays 'inputcomponent', 'User Info', 'Name: Soham kale', 'Email: soham.kale@example.com'.
  3. Open Browser DevTools (F12 -> Console) to see Username and User Email logged in ngOnInit.
================================================================================
