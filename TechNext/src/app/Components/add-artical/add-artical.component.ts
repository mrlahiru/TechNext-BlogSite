import { Component } from '@angular/core';
import { Artical, ArticalService } from '../../Services/artical.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-add-artical',
  standalone: false,
  templateUrl: './add-artical.component.html',
  styleUrl: './add-artical.component.css'
})
export class AddArticalComponent {

  onFileChange(event: any, field: 'articalImage' | 'articalImage2' | 'articalImage3') {
    const file = event.target.files[0];
    if (file) {
      this.artical[field] = file;
    }
  }


  articals: Artical[] = [];

  artical: Artical = {
    title: '',
    description: '',
    paragraph1: '',
    paragraph2: '',
    paragraph3: '',
    articalImage: {} as File,
    articalImage2: {} as File,
    articalImage3: {} as File,
    activeState: false, // or false, depending on default
    // createdDate: new Date(), // default to current date
    writerId: 0 // assign actual writerId dynamically if needed
  };


  constructor(private articalService: ArticalService) {}

  saveArtical() {
    this.articalService.addArtical(this.artical).subscribe({
      next: () => {
        Swal.fire({
          icon: 'success',
          title: 'Article Submitted!',
          text: 'Article saved successfully.',
          confirmButtonColor: '#3085d6'
        });
        // this.resetForm();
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
    this.artical = {
      title: '',
      description: '',
      paragraph1: '',
      paragraph2: '',
      paragraph3: '',
      articalImage: null as unknown as File,
      articalImage2: null as unknown as File,
      articalImage3: null as unknown as File,
      activeState: true, // or false depending on default logic
      // createdDate: new Date(), // sets to current date/time
      writerId: 0 // reset to default; update dynamically if needed
    };
  }

}
