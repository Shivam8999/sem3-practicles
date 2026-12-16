import { Component, OnInit, Input } from '@angular/core';
@Component({
  selector: 'app-user',
  templateUrl: './user.component.html',
  styleUrls: ['./user.component.css']
})
export class UserComponent implements OnInit {
  @Input() userName!: string;
  @Input() userEmail!: string;
  constructor() { }
  ngOnInit(): void {
    console.log("Username:", this.userName);
    console.log("User Email:", this.userEmail);
  }
}
