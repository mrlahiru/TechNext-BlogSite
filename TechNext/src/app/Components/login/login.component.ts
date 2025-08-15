import { Component } from '@angular/core';
import { LoginService, LoginRequest } from '../../Services/login.service';
import Swal from 'sweetalert2';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  standalone: false,
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  loginData: LoginRequest = {
    email: '',
    password: '',
    userId: 0
  };

  loginStatus: string = '';

  constructor(private loginService: LoginService, private router: Router) {}

  loginUser() {
    if (!this.loginData.email || !this.loginData.password) {
      Swal.fire({
        icon: 'error',
        title: 'Missing credentials',
        text: 'Please enter both email and password',
        confirmButtonColor: '#d33',
        confirmButtonText: 'Try Again'
      });
      return;
    }

    this.loginService.loginReader(this.loginData).subscribe({
      next: (response) => {
        const user = response.data;
        const userType = user.userType;
        const userId = user.userId;

        // ✅ Store userId and email correctly
        this.loginService.login(userId, user.email, this.loginData.password);

        Swal.fire({
          icon: 'success',
          title: 'Login Successful',
          text: `Welcome ${userType.toLowerCase()}!`,
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'OK'
        }).then(() => {
          if (userType === 'READER') {
            this.router.navigate(['/artical']);
          } else if (userType === 'WRITER') {
            this.router.navigate(['/dashboardWriter']);
          }else if (userType === 'ADMIN') {
            this.router.navigate(['/adminDashbord']);
          } else {
            this.router.navigate(['/']);
          }
        });

        this.loginStatus = '';
      },
      error: () => {
        Swal.fire({
          icon: 'error',
          title: 'Login Failed',
          text: 'Invalid email or password',
          confirmButtonColor: '#d33',
          confirmButtonText: 'Try Again'
        });

        this.loginStatus = 'Login failed. Please check your credentials.';
      }
    });
  }
}
