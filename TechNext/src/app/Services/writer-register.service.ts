import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';



export interface Writer {
id:number;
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
export class WriterRegisterService {

  private baseUrl = 'http://localhost:8087/api/v1/writer';

  constructor(private http: HttpClient) {}

  addPassenger(writer: Writer): Observable<any> {
    const formData = new FormData();
    formData.append('fullName', writer.fullName);
    formData.append('email', writer.email);
    formData.append('password', writer.password);
    formData.append('userType', 'WRITER'); // default value
    formData.append('profileImage', writer.profileImage); // profile image as File
    formData.append('createdDate', writer.createdDate.toISOString());

    return this.http.post(`${this.baseUrl}/save`, formData);

  }
}
