import { Component } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root', standalone: true,
  imports: [RouterLink, RouterLinkActive, RouterOutlet],
  template: `
    <header><div class="header-inner"><a class="brand" routerLink="/">Student Management</a>
      <nav><a routerLink="/" routerLinkActive="active" [routerLinkActiveOptions]="{exact:true}">Dashboard</a>
      <a routerLink="/students" routerLinkActive="active">Students</a></nav></div></header>
    <main><router-outlet /></main>
  `
})
export class AppComponent {}
