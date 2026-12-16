import { Component, OnInit } from '@angular/core';
@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent implements OnInit {
  title = 'Angular 13 Game List';
  games: string[] = [];
  showGamesList = false;
  constructor() {}
  ngOnInit(): void {
    // Initialize any default values here
    this.games = []; // Empty by default
  }
  showGames(): void {
    this.games = [
      'Minecraft',
      'Basketball',
      'Football',
      'kho-kho',
      'Cricket'
    ];
    this.showGamesList = true;
  }
}
