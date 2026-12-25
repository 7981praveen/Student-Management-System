import { Component, OnInit, inject } from '@angular/core';
import { RouterLink } from '@angular/router';
import { StudentService } from '../../services/student.service';

@Component({
  selector: 'app-dashboard', standalone: true, imports: [RouterLink],
  template: `<h1>Dashboard</h1><p class="muted">Manage student registrations and course information.</p>
    <section class="panel dashboard">
      <div><p class="muted">Total students</p>
      @if (loading) { <p>Loading...</p> } @else if (error) { <p class="error">{{error}}</p> } @else { <strong class="count">{{total}}</strong> }</div>
      <a class="button" routerLink="/students">Manage students</a>
    </section>`
})
export class DashboardComponent implements OnInit {
  private service = inject(StudentService);
  total = 0; loading = true; error = '';
  ngOnInit() {
    this.service.getStudents().subscribe({
      next: students => { this.total = students.length; this.loading = false; },
      error: () => { this.error = 'Could not load students.'; this.loading = false; }
    });
  }
}
