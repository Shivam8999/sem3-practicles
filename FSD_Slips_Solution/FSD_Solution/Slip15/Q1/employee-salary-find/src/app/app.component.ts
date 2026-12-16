import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {

  employees = [
    { id: 101, name: 'Amit', salary: 22000 },
    { id: 102, name: 'Sneha', salary: 30000 },
    { id: 103, name: 'Rahul', salary: 28000 },
    { id: 104, name: 'Priya', salary: 20000 }
  ];

  emp = this.employees.find(e => e.salary > 25000);
}
