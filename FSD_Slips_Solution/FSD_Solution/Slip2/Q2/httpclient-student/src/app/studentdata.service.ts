import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map, filter, tap } from 'rxjs/operators';
export interface Student {
id: number;
grade: string;
name: string;
}
@Injectable({
providedIn: 'root'

})
export class StudentdataService {
private apiUrl = 'api/students'; // Adjust the URL to your actual endpoint
constructor(private http: HttpClient) { }
getBooks(): Observable<Student[]> {
return this.http.get<Student[]>(this.apiUrl).pipe(
// Log the raw data
tap(data => console.log('Raw Data:', data)),
// Ensure data is present and filter students with grade 'A'
filter((students: Student[]) => students.length > 0),
map((students: Student[]) =>
students
.filter(student => student.grade === 'A') // Only students with grade 'A'
.map(student => ({
...student,
name: student.name.toUpperCase() // Capitalize names
}))
),
// Log the transformed data
tap(data => console.log('Transformed Data:', data))
);
}
}
