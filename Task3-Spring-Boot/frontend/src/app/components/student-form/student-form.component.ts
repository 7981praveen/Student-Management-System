import { Component, EventEmitter, Input, Output, OnChanges, SimpleChanges, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Student, StudentInput } from '../../models/student';

@Component({
  selector: 'app-student-form', standalone: true, imports: [ReactiveFormsModule],
  templateUrl: './student-form.component.html'
})
export class StudentFormComponent implements OnChanges {
  @Input() student: Student | null = null;
  @Input() busy = false;
  @Input() resetToken = 0;
  @Output() saved = new EventEmitter<StudentInput>();
  @Output() cancelled = new EventEmitter<void>();

  form = inject(FormBuilder).nonNullable.group({
    fullName: ['', [Validators.required, Validators.pattern(/^\s*\S.{0,98}\S\s*$/), Validators.maxLength(100)]],
    email: ['', [Validators.required, Validators.email, Validators.maxLength(150)]],
    course: ['', [Validators.required, Validators.pattern(/.*\S.*/), Validators.maxLength(100)]],
    age: [18, [Validators.required, Validators.min(16), Validators.max(100), Validators.pattern(/^\d+$/)]]
  });
  ngOnChanges(changes: SimpleChanges) {
    if (!changes["student"] && !changes["resetToken"]) return;
    if (this.student) this.form.reset({ fullName: this.student.fullName, email: this.student.email, course: this.student.course, age: this.student.age });
    else this.form.reset({ fullName: '', email: '', course: '', age: 18 });
  }
  invalid(field: keyof StudentInput) {
    const control = this.form.controls[field];
    return control.invalid && control.touched;
  }
  submit() {
    this.form.markAllAsTouched();
    if (this.form.invalid || this.busy) return;
    const value = this.form.getRawValue();
    this.saved.emit({ ...value, fullName: value.fullName.trim(), email: value.email.trim().toLowerCase(), course: value.course.trim() });
  }
}
