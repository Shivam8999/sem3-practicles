import { Component } from '@angular/core';
interface Bank {
  name: string;
  micr: string;
  ifsc: string;
  address: string;
}
@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  banks: Bank[] = [
    {
      name: 'HDFC',
      micr: '123456789',
      ifsc: 'FNB0001234',
      address: 'Chinchwad'
    },
    {
      name: 'SBI',
      micr: '987654321',
      ifsc: 'PTB0009876',
      address: 'Pimpri'
    },
    {
      name: 'TJSB',
      micr: '987654323',
      ifsc: 'TJB0009876',
      address: 'Pune'
    },
  ];
}
