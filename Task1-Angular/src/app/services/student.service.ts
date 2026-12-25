import { Injectable } from '@angular/core';
import { Observable, of, throwError } from 'rxjs';
import { Student, StudentInput } from '../models/student';

@Injectable({ providedIn: 'root' })
export class StudentService {
  private students: Student[] = [];
  private nextId = 1;

  getStudents(): Observable<Student[]> {
    return of(this.students.map(s => ({ ...s })));
  }
  addStudent(input: StudentInput): Observable<Student> {
    if (this.duplicate(input.email)) return throwError(() => new Error('Email already exists.'));
    const student = { ...input, id: this.nextId++ };
    this.students.push(student);
    return of({ ...student });
  }
  updateStudent(id: number, input: StudentInput): Observable<Student> {
    const index = this.students.findIndex(s => s.id === id);
    if (index === -1) return throwError(() => new Error('Student not found.'));
    if (this.duplicate(input.email, id)) return throwError(() => new Error('Email already exists.'));
    const student = { ...input, id };
    this.students[index] = student;
    return of({ ...student });
  }
  deleteStudent(id: number): Observable<void> {
    if (!this.students.some(s => s.id === id)) return throwError(() => new Error('Student not found.'));
    this.students = this.students.filter(s => s.id !== id);
    return of(undefined);
  }
  searchStudents(students: Student[], query: string): Student[] {
    const q = query.trim().toLowerCase();
    return students.filter(s => [s.fullName, s.email, s.course].some(v => v.toLowerCase().includes(q)));
  }
  private duplicate(email: string, exclude?: number): boolean {
    return this.students.some(s => s.email.toLowerCase() === email.toLowerCase() && s.id !== exclude);
  }
}
