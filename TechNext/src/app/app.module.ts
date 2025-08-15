import { NgModule } from '@angular/core';
import { BrowserModule, provideClientHydration, withEventReplay } from '@angular/platform-browser';
import { FormsModule } from '@angular/forms'; // ✅ Correct import
import { LucideAngularModule } from 'lucide-angular';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { ReaderRegisterComponent } from './Components/reader-register/reader-register.component';
import { HttpClientModule } from '@angular/common/http';
import { LoginComponent } from './Components/login/login.component';
import { NavbarComponent } from './Components/navbar/navbar.component';
import { ReaderProfileComponent } from './Components/reader-profile/reader-profile.component';
import { AddArticalComponent } from './Components/add-artical/add-artical.component';
import { ArticalComponent } from './Components/artical/artical.component';
import { SidebarComponent } from './Components/sidebar/sidebar.component';
import { DashboardwriterComponent } from './Components/dashboardwriter/dashboardwriter.component';
import { ReaderprofilenewComponent } from './Components/readerprofilenew/readerprofilenew.component';
import { ManageArticalsComponent } from './Components/manage-articals/manage-articals.component';
import { PlagiarismCheckerComponent } from './Components/plagiarism-checker/plagiarism-checker.component';
import { WriterRegisterComponent } from './Components/writer-register/writer-register.component';
import { WriterProfileComponent } from './Components/writer-profile/writer-profile.component';
import { AdminSidebarComponent } from './Components/admin-sidebar/admin-sidebar.component';
import { AdminDashbordComponent } from './Components/admin-dashbord/admin-dashbord.component';
import { AdmindashbordComponent } from './Components/admindashbord/admindashbord.component';

@NgModule({
  declarations: [
    AppComponent,
    ReaderRegisterComponent,
    LoginComponent,
    NavbarComponent,
    ReaderProfileComponent,
    AddArticalComponent,
    ArticalComponent,
    SidebarComponent,
    DashboardwriterComponent,
    ReaderprofilenewComponent,
    ManageArticalsComponent,
    PlagiarismCheckerComponent,
    WriterRegisterComponent,
    WriterProfileComponent,
    AdminSidebarComponent,
    AdminDashbordComponent,
    AdmindashbordComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    FormsModule,
    HttpClientModule,
    LucideAngularModule

  ],

  providers: [
    provideClientHydration(withEventReplay())
  ],
  bootstrap: [AppComponent]
})
export class AppModule { }
