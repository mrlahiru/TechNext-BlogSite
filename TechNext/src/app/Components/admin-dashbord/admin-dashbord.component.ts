import { Component } from '@angular/core';

@Component({
  selector: 'app-admin-dashbord',
  standalone: false,
  templateUrl: './admin-dashbord.component.html',
  styleUrl: './admin-dashbord.component.css'
})
export class AdminDashbordComponent {

  totalWriters = 12;
pendingDrafts = 5;
reportsCount = 3;

recentLogs = [
  { message: 'Writer John added a new draft.', timestamp: new Date() },
  { message: 'Draft #342 reviewed by Admin.', timestamp: new Date() },
  { message: 'Plagiarism check passed for post #111.', timestamp: new Date() },
];

}
