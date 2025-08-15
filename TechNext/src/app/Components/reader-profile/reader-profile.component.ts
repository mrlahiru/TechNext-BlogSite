import { Component, OnInit } from '@angular/core';
import { ReaderProfileService } from '../../Services/reader-profile.service';

@Component({
  selector: 'app-reader-profile',
  standalone: false,
  templateUrl: './reader-profile.component.html',
  styleUrl: './reader-profile.component.css'
})
export class ReaderProfileComponent implements OnInit {
  profile: any = {};
  profileImage: string = '';

  constructor(private readerProfileService: ReaderProfileService) {}

  ngOnInit(): void {
    const email = localStorage.getItem('user_Email');
    const password = localStorage.getItem('user_Password');

    if (email && password) {
      this.readerProfileService.getProfile(email, password).subscribe(
        (response) => {
          console.log('Full Profile Response:', response);

          // Step 1: Try to get the actual profile data
          const data = response?.data ?? response;

          // Step 2: Check if it's an array or object
          if (Array.isArray(data)) {
            this.profile = data[0]; // Take the first profile if array
          } else {
            this.profile = data;
          }

          console.log('Parsed Profile Object:', this.profile);

          // Step 3: Try multiple possible keys for user ID
          const userId =
            this.profile?.userId ??
            this.profile?.id ??
            this.profile?.loginId ??
            this.profile?.readerId;

          if (userId) {
            localStorage.setItem('userId', userId.toString());
            console.log('User ID saved to localStorage:', userId);
          } else {
            console.warn('No userId found in the profile object.');
          }

          // Step 4: Handle profile image
          if (this.profile?.profileImage) {
            this.profileImage = this.profile.profileImage;
          } else {
            console.warn('No profile image found.');
          }
        },
        (error) => {
          console.error('Error fetching profile:', error);
        }
      );
    } else {
      console.error('Email or password missing in localStorage');
    }
  }

}
