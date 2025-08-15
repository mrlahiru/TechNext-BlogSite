import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ReaderProfileService {

  private baseUrl = 'http://localhost:8087/api/v1/reader';

  constructor(private http: HttpClient) {}

  /**
   * Sends login credentials to backend to fetch profile data
   * @param email - User email
   * @param password - User password
   * @returns Observable of profile data
   */
  getProfile(email: string, password: string): Observable<any> {
    const loginData = {
      email: email,
      password: password
    };

    return this.http.post<any>(`${this.baseUrl}/login`, loginData);

  }

}
