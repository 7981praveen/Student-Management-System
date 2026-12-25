import { Component, OnInit, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Student, StudentInput } from '../../models/student';
import { StudentService } from '../../services/student.service';
import { StudentFormComponent } from '../student-form/student-form.component';
import { finalize } from 'rxjs';

@Component({
  selector: 'app-student-list', standalone: true,
  imports: [FormsModule, StudentFormComponent],
  templateUrl: './student-list.component.html'
})
export class StudentListComponent implements OnInit {
  private service = inject(StudentService);
  students: Student[] = [];
  editing: Student | null = null;
  query = ''; success = ''; error = '';
  loading = false; busy = false; resetToken = 0;
  get filtered() { return this.service.searchStudents(this.students, this.query); }
  ngOnInit() { this.load(); }
  load() {
    this.loading = true;
    this.service.getStudents().pipe(finalize(() => this.loading = false)).subscribe({
      next: students => this.students = students,
      error: error => this.error = this.message(error)
    });
  }
  edit(student: Student) {
    this.editing = { ...student };
    this.success = ''; this.error = '';
    document.getElementById('fullName')?.focus();
  }
  cancel() { this.editing = null; this.resetToken++; }
  save(input: StudentInput) {
    if (this.busy) return;
    this.success = ''; this.error = ''; this.busy = true;
    const editing = this.editing;
    const request = editing ? this.service.updateStudent(editing.id, input) : this.service.addStudent(input);
    request.pipe(finalize(() => this.busy = false)).subscribe({
      next: () => {
        this.success = editing ? 'Student updated.' : 'Student registered.';
        this.cancel(); this.load();
      },
      error: error => this.error = this.message(error)
    });
  }
  remove(student: Student) {
    if (this.busy || !window.confirm('Delete ' + student.fullName + '?')) return;
    this.success = ''; this.error = ''; this.busy = true;
    this.service.deleteStudent(student.id).pipe(finalize(() => this.busy = false)).subscribe({
      next: () => {
        if (this.editing?.id === student.id) this.cancel();
        this.success = 'Student deleted.'; this.load();
      },
      error: error => this.error = this.message(error)
    });
  }
  private message(error: any): string {
    return error?.error?.message || error?.message || 'Request failed. Please try again.';
  }
}
