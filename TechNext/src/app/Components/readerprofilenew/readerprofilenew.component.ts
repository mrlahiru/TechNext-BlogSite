import { Component, OnInit } from '@angular/core';
import { ReaderProfileService } from '../../Services/reader-profile.service';

@Component({
  selector: 'app-readerprofilenew',
  standalone: false,
  templateUrl: './readerprofilenew.component.html',
  styleUrl: './readerprofilenew.component.css'
})
export class ReaderprofilenewComponent implements OnInit {

  profile: any = {};
  profileImage: string = '';

  constructor(private readerProfileService: ReaderProfileService) {}

  ngOnInit(): void {
    const email = localStorage.getItem('userEmail');
    const password = localStorage.getItem('userPassword');

    if (email && password) {
      this.readerProfileService.getProfile(email, password).subscribe(
        (response) => {
          console.log('Profile Response:', response); // Debug log

          this.profile = response.data || response; // Adapt if needed

          if (this.profile?.profileImage) {
            this.profileImage = this.profile.profileImage;
          } else {
            console.warn('No profile image found in the response.');
          }
        },
        (error) => {
          console.error('Error fetching profile:', error);
        }
      );
    } else {
      console.error('User credentials not found in localStorage');
    }
  }

}
