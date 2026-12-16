================================================================================
SPPU M.Sc. (Computer Science) Sem-III | FSD-II Practical Exam Solution
Slip No  : 2  |  Question: Q1  |  Marks: 15
================================================================================
QUESTION:
Write an Angular 13 application to print details of bank (bank name, MICR code, IFSC code, address etc.) in tabular form using *ngFor.

BLOG REFERENCE:
Slip solution angular framework 13(FSD-II) - Section 1: Bank Details Table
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

  ng new bank-details --routing=true --style=css
  cd bank-details
  # If prompted interactively choose Routing = Yes (needed by AppRoutingModule in app.module.ts), Stylesheet = CSS.

--------------------------------------------------------------------------------
STEP 2: COPY THE CODE FILES INTO YOUR PROJECT
--------------------------------------------------------------------------------
The 'bank-details' folder next to this README.txt contains ONLY the files you
need to create or edit (without node_modules or boilerplate).

Quick way: Copy the entire contents of the code folder below into your
newly created 'bank-details' project and choose 'Replace files in destination'.

Files to create / edit:
  1. Copy / Replace existing file at:
       Source (in this folder): bank-details\src\app\app.component.ts
       Target (in your project): <your-location>\bank-details\src\app\app.component.ts
  2. Copy / Replace existing file at:
       Source (in this folder): bank-details\src\app\app.component.html
       Target (in your project): <your-location>\bank-details\src\app\app.component.html
  3. Copy / Replace existing file at:
       Source (in this folder): bank-details\src\app\app.module.ts
       Target (in your project): <your-location>\bank-details\src\app\app.module.ts

--------------------------------------------------------------------------------
STEP 3: HOW TO RUN & VERIFY OUTPUT
--------------------------------------------------------------------------------
Inside the 'bank-details' directory, run:

  ng serve -o

Expected Output:
  1. Browser opens at http://localhost:4200/
  2. Heading 'Bank Details' and a table with columns Bank Name, MICR Code, IFSC Code, Address
     showing HDFC, SBI, and TJSB rows.
================================================================================
