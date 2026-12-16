================================================================================
SPPU M.Sc. (Computer Science) Sem-III | FSD-II Practical Exam Solution
Slip No  : 3  |  Question: Q1  |  Marks: 15
================================================================================
QUESTION:
Write an Angular 13 component to display list of games stored in an array on click of button using (click) and also demonstrate ngOnInit and interpolation.

BLOG REFERENCE:
Slip solution angular framework 13(FSD-II) - Section 2: Game List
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

  ng new game-list --routing=false --style=css
  cd game-list

--------------------------------------------------------------------------------
STEP 2: COPY THE CODE FILES INTO YOUR PROJECT
--------------------------------------------------------------------------------
The 'game-list' folder next to this README.txt contains ONLY the files you
need to create or edit (without node_modules or boilerplate).

Quick way: Copy the entire contents of the code folder below into your
newly created 'game-list' project and choose 'Replace files in destination'.

Files to create / edit:
  1. Copy / Replace existing file at:
       Source (in this folder): game-list\src\app\app.component.ts
       Target (in your project): <your-location>\game-list\src\app\app.component.ts
  2. Copy / Replace existing file at:
       Source (in this folder): game-list\src\app\app.component.html
       Target (in your project): <your-location>\game-list\src\app\app.component.html

--------------------------------------------------------------------------------
STEP 3: HOW TO RUN & VERIFY OUTPUT
--------------------------------------------------------------------------------
Inside the 'game-list' directory, run:

  ng serve -o

Expected Output:
  1. Browser opens at http://localhost:4200/ showing 'Angular 13 Game List' and a 'Show Games' button.
  2. Click 'Show Games' -> displays list: Minecraft, Basketball, Football, kho-kho, Cricket.
================================================================================
