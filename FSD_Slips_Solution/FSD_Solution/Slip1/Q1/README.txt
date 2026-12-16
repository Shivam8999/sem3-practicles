================================================================================
SPPU M.Sc. (Computer Science) Sem-III | FSD-II Practical Exam Solution
Slip No  : 1  |  Question: Q1  |  Marks: 15
================================================================================
QUESTION:
Write an Angular 13 component for addition of two numbers using ngModel, property binding and interpolation. And also demonstrate *ngIf, [disabled] and (click) directives on button component.

BLOG REFERENCE:
Slip 1(a) Write an Angular 13 application addition of two numbers using ng-init, ng-model & ng-bind. And also demonstrate ng-show, ng-disabled, ng-click directives on button component.
URL: https://pratibharupali.blogspot.com/2025/10/slip-1a-write-angular-13-application.html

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

  ng new addition-app --routing=false --style=css
  cd addition-app
  # Note: Blog uses 'ng new slip1'; if prompted interactively choose Routing = No, Stylesheet = CSS.

--------------------------------------------------------------------------------
STEP 2: COPY THE CODE FILES INTO YOUR PROJECT
--------------------------------------------------------------------------------
The 'addition-app' folder next to this README.txt contains ONLY the files you
need to create or edit (without node_modules or boilerplate).

Quick way: Copy the entire contents of the code folder below into your
newly created 'addition-app' project and choose 'Replace files in destination'.

Files to create / edit:
  1. Copy / Replace existing file at:
       Source (in this folder): addition-app\src\app\app.component.ts
       Target (in your project): <your-location>\addition-app\src\app\app.component.ts
  2. Copy / Replace existing file at:
       Source (in this folder): addition-app\src\app\app.component.html
       Target (in your project): <your-location>\addition-app\src\app\app.component.html
  3. Copy / Replace existing file at:
       Source (in this folder): addition-app\src\app\app.module.ts
       Target (in your project): <your-location>\addition-app\src\app\app.module.ts

--------------------------------------------------------------------------------
STEP 3: HOW TO RUN & VERIFY OUTPUT
--------------------------------------------------------------------------------
Inside the 'addition-app' directory, run:

  ng serve -o

Expected Output:
  1. Browser opens at http://localhost:4200/
  2. Enter First Number and Second Number (e.g. 10 and 20).
  3. Click 'Compute Sum'.
  4. 'Result: 30' appears (*ngIf) and the button becomes disabled ([disabled]).
================================================================================
