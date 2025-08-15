import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { ReaderRegisterComponent } from './Components/reader-register/reader-register.component';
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
import { AdminSidebarComponent } from './Components/admin-sidebar/admin-sidebar.component';
import { AdminDashbordComponent } from './Components/admin-dashbord/admin-dashbord.component';

const routes: Routes = [

  {
    path:"",redirectTo:"artical",pathMatch:"full"
  },
  {
    path:"readerRegister",component:ReaderRegisterComponent
  },
  {
    path:"login",component:LoginComponent
  },
  {
    path:"navbar",component:NavbarComponent
  },
  {
    path:"readerProfile",component:ReaderProfileComponent
  },
  {
    path:"addArtical",component:AddArticalComponent
  },
  {
    path:"artical",component:ArticalComponent
  },
  {
    path:"sidebar",component:SidebarComponent
  },
  {
    path:"dashboardWriter",component:DashboardwriterComponent
  },

  {
    path:"manageArticals",component:ManageArticalsComponent
  },
  {
    path:"plagiarismChecker",component:PlagiarismCheckerComponent
  },
  {
    path:"writerRegister",component:WriterRegisterComponent
  },
  {
    path:"adminSidebar",component:AdminSidebarComponent
  },
  {
    path:"adminDashbord",component:AdminDashbordComponent
  }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
