import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { Courses } from './courses/courses';
import { CourseForms } from './course-forms/course-forms';

const routes: Routes = [
	{ path: '', component: Courses },
	{ path: 'new', component: CourseForms },
];

@NgModule({
  imports: [RouterModule.forChild(routes)],
  exports: [RouterModule],
})
export class CoursesRoutingModule {}