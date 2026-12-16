import { Component,OnInit } from '@angular/core';
import {StudentdataService, Student} from './studentdata.service'
import { Observable } from 'rxjs';
@Component({
selector: 'app-root',
templateUrl: './app.component.html',
styleUrls: ['./app.component.css']
})
export class AppComponent implements OnInit {
title = 'student';
students$!:Observable<Student[]>;

constructor(private studentds: StudentdataService) { }
ngOnInit(): void {
this.students$=this.studentds.getBooks();
}
}
