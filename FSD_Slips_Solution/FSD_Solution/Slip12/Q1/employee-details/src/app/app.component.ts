import { Component } from '@angular/core';
interface Employee {
  name: string;
  empId: number;
  pinCode: string;
  address: string;
}
@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  employees: Employee[] = [
    {
      name: 'Ramesh Kulkarni',
      empId: 101,
      pinCode: '411038',
      address: 'Chinchwad'
    },
    {
      name: 'Priya Joshi',
      empId: 102,
      pinCode: '411019',
      address: 'Pimpri'
    },
    {
      name: 'Sanjay Shinde',
      empId: 103,
      pinCode: '411004',
      address: 'Pune'
    },
  ];
}
