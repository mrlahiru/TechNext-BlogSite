import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';


export interface Reader {

  fullName: string;
  email: string;
  password: string;
  userType: 'READER' | 'WRITER'| 'ADMIN';
  profileImage: File; // Include this in your form
  createdDate: Date;

}

@Injectable({
  providedIn: 'root'
})
export class ReaderRegisterService {


  private baseUrl = 'http://localhost:8087/api/v1/reader';

  constructor(private http: HttpClient) {}

  addPassenger(reader: Reader): Observable<any> {
    const formData = new FormData();
    formData.append('fullName', reader.fullName);
    formData.append('email', reader.email);
    formData.append('password', reader.password);
    formData.append('userType', 'READER'); // default value
    formData.append('profileImage', reader.profileImage); // profile image as File
    formData.append('createdDate', reader.createdDate.toISOString());

    return this.http.post(`${this.baseUrl}/save`, formData);
  }}
