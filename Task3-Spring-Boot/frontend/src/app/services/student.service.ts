import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Student, StudentInput } from '../models/student';

@Injectable({ providedIn: 'root' })
export class StudentService {
  private http = inject(HttpClient);
  private url = 'http://localhost:8080/api/students';
  getStudents(): Observable<Student[]> { return this.http.get<Student[]>(this.url); }
  addStudent(input: StudentInput): Observable<Student> { return this.http.post<Student>(this.url, input); }
  updateStudent(id: number, input: StudentInput): Observable<Student> { return this.http.put<Student>(this.url + '/' + id, input); }
  deleteStudent(id: number): Observable<void> { return this.http.delete<void>(this.url + '/' + id); }
  searchStudents(students: Student[], query: string): Student[] {
    const q = query.trim().toLowerCase();
    return students.filter(s => [s.fullName, s.email, s.course].some(v => v.toLowerCase().includes(q)));
  }
}
