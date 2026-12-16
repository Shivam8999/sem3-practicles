import { Component } from '@angular/core';
interface Company {
  id: number;
  name: string;
  workforce: number;
}
@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  companies: Company[] = [
    { id: 1, name: 'Alpha Corp', workforce: 25 },
    { id: 2, name: 'Beta Ltd', workforce: 45 },
    { id: 3, name: 'Gamma LLC', workforce: 30 }
  ];
  foundCompany?: Company;
  findCompany(): void {
    this.foundCompany = this.companies.find(c => c.workforce > 30);
  }
}
