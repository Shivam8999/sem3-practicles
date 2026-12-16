import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  num1: number = 0;
  num2: number = 0;
  result: number = 0;
  disableButton: boolean = false;
  showResult: boolean = false;

  add(): void {
    this.result = this.num1 + this.num2;
    this.disableButton = true;  // Disable the button after calculation
    this.showResult = true;      // Show the computed result
  }
}
