import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { BehaviorSubject, Observable, throwError } from 'rxjs';

export interface LoginRequest {
  userId: number;
  email: string;
  password: string;
}

@Injectable({
  providedIn: 'root'
})
export class LoginService {
  private baseUrl = 'http://localhost:8087/api/v1/reader';
  private baseUrl2 = 'http://localhost:8087/api/v1/writer';

  private loggedIn = new BehaviorSubject<boolean>(false);
  isLoggedIn$: Observable<boolean> = this.loggedIn.asObservable();

  constructor(private http: HttpClient) {
    this.checkLoginStatus(); // Check if user is already logged in
  }

  // API call for login
  loginReader(credentials: LoginRequest): Observable<any> {
    return this.http.post(`${this.baseUrl}/login`, credentials);
  }

  // ✅ Set session info after successful login
  login(userId: number, email: string, password: string): void {
    localStorage.setItem('user_id', userId.toString());
    localStorage.setItem('user_Email', email);
    localStorage.setItem('user_Password', password); // ✅ store password
    localStorage.setItem('authToken', 'some-token'); // Optional: Replace with real token
    this.loggedIn.next(true);
  }

  logout(): void {
    localStorage.removeItem('user_id');
    localStorage.removeItem('user_Email');
    localStorage.removeItem('user_Password');
    localStorage.removeItem('authToken');
    this.loggedIn.next(false);
  }

  checkLoginStatus(): void {
    const email = localStorage.getItem('user_Email');
    const token = localStorage.getItem('authToken');
    this.loggedIn.next(!!(email && token));
  }
}
