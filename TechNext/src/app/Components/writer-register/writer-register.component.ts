import { Component } from '@angular/core';
import Swal from 'sweetalert2';
import { Writer, WriterRegisterService } from '../../Services/writer-register.service';

@Component({
  selector: 'app-writer-register',
  standalone: false,
  templateUrl: './writer-register.component.html',
  styleUrl: './writer-register.component.css'
})
export class WriterRegisterComponent {
  writers: Writer[] = [];
  writer: Writer = {
    id:0,
    fullName: '',
    email: '',
    password: '',
    userType: 'READER',
    profileImage: {} as File,
    createdDate: new Date() // Set current date or assign dynamically

  };

  constructor(private writerRegisterService: WriterRegisterService) {}

  onFileChange(event: any) {
    const file: File = event.target.files[0];
    if (file) {
      this.writer.profileImage = file;
    }
  }

  saveReader() {
    this.writerRegisterService.addPassenger(this.writer).subscribe({
      next: () => {
        Swal.fire({
          icon: 'success',
          title: 'Writer!',
          text: 'Writer registered successfully.',
          confirmButtonColor: '#3085d6'
        });
        this.resetForm();
      },
      error: () => {
        Swal.fire({
          icon: 'error',
          title: 'Oops...',
          text: 'Something went wrong! Please try again.',
          confirmButtonColor: '#d33'
        });
      }
    });
  }

  resetForm() {
    this.writer = {
      id:0,
      fullName: '',
      email: '',
      password: '',
      userType: 'WRITER',
      profileImage: null as unknown as File,
      createdDate: new Date() // sets to current date/time
    };

  }
}
