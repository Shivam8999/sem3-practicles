import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  title = 'student';
  students=[
    { id:1,name:'sonu',course:'FYBSc',marks:60 },
    { id:2,name:'Ram',course:'FYBSc',marks:60 },
    { id:1,name:'sonu',course:'FYBSc',marks:60 }
  ];
}
