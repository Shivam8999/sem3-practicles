import { Component } from '@angular/core';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {

  students = [
    { name: 'Amit', sport: 'Cricket' },
    { name: 'Sneha', sport: 'Basketball' },
    { name: 'Rahul', sport: 'Football' },
    { name: 'Priya', sport: 'Basketball' },
    { name: 'Neha', sport: 'Badminton' },
    { name: 'Akshay', sport: 'Basketball' }
  ];

  basketballPlayers = this.students
    .filter(student => student.sport === 'Basketball')
    .map(student => student.name);
}
