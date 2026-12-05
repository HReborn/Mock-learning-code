import { Component } from '@angular/core';
import { MatTableModule } from '@angular/material/table';
import {MatCardModule} from '@angular/material/card';
import {MatToolbarModule} from '@angular/material/toolbar';
import { CoursesService } from '../services/courses-service';
import { Course } from '../model/course';

@Component({
  selector: 'app-courses',
  imports: [
	MatTableModule,
	MatCardModule,
	MatToolbarModule,
  ],
  templateUrl: './courses.html',
  styleUrl: './courses.scss',
})
export class Courses {
		
	constructor(private coursesService:CoursesService) {
		this.courses = this.coursesService.list();
	}
	courses:Course[];
	displayedColumns: string[] = ['name', 'category'];
}
