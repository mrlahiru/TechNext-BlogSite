import { Component ,OnInit} from '@angular/core';

@Component({
  selector: 'app-navbar',
  standalone: false,
  templateUrl: './navbar.component.html',
  styleUrl: './navbar.component.css'
})
export class NavbarComponent implements OnInit  {
  isLoggedIn: boolean = false;
  userEmail: string = '';

  ngOnInit(): void {
    const email = localStorage.getItem('user_Email');
    const password = localStorage.getItem('user_Password'); // Fixed typo
    if (email && password) {
      this.isLoggedIn = true;
      this.userEmail = email;
    }
  }

  logout(): void {
    localStorage.removeItem('user_Email');
    localStorage.removeItem('user_Password');
    this.isLoggedIn = false;
    window.location.href = '/login';
  }
}
