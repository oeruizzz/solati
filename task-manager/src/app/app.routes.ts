import { Routes } from '@angular/router';
import { TaskComponent } from './task/task'

export const routes: Routes = [
    { path: 'task', component: TaskComponent },
    { path: '', redirectTo: 'task', pathMatch: 'full' }
];
