import { Component } from '@angular/core';
import { ReaderRegisterService, Reader } from '../../Services/reader-register.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-reader-register',
  standalone: false,
  templateUrl: './reader-register.component.html',
  styleUrl: './reader-register.component.css'
})
export class ReaderRegisterComponent {

  currentDate: Date = new Date(); // current date/time for display

  readers: Reader[] = [];
  reader: Reader = {
    fullName: '',
    email: '',
    password: '',
    userType: 'READER',
    profileImage: {} as File,
    createdDate: new Date() // Set current date or assign dynamically

  };

  constructor(private readerRegisterService: ReaderRegisterService) {}

  onFileChange(event: any) {
    const file: File = event.target.files[0];
    if (file) {
      this.reader.profileImage = file;
    }
  }

  saveReader() {
    this.readerRegisterService.addPassenger(this.reader).subscribe({
      next: () => {
        Swal.fire({
          icon: 'success',
          title: 'Reader!',
          text: 'Reader registered successfully.',
          confirmButtonColor: '#3085d6',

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
    this.reader = {
      fullName: '',
      email: '',
      password: '',
      userType: 'READER',
      profileImage: null as unknown as File,
      createdDate: new Date() // sets to current date/time
    };

  }
}
