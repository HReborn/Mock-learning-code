import { Component } from '@angular/core';
import { AsyncPipe } from '@angular/common'; 
import { MatTableModule } from '@angular/material/table';
import {MatCardModule} from '@angular/material/card';
import {MatToolbarModule} from '@angular/material/toolbar';
import { CoursesService } from '../services/courses-service';
import { Course } from '../model/course';
import { Observable } from 'rxjs';
import {MatProgressSpinnerModule} from '@angular/material/progress-spinner';
import { CategoryPipe } from '../../shared/pipes/category-pipe';
import {MatIconModule} from '@angular/material/icon';
import { ActivatedRoute, Router } from '@angular/router';
@Component({
  selector: 'app-courses',
  imports: [
	MatTableModule,
	MatCardModule,
	MatToolbarModule,
	MatProgressSpinnerModule,
	AsyncPipe,
	CategoryPipe,
	MatIconModule,
  ],
  templateUrl: './courses.html',
  styleUrl: './courses.scss',
})
export class Courses {
	
	constructor(
		private coursesService:CoursesService,
		private router:Router,
		private route:ActivatedRoute
	) {
		this.courses$ = this.coursesService.list();
	}
		// The API call will return an Observable, but the mat-table knows how to handle and async it so we don't need to tell the table to
		// async it and we also don't need to extract the info from the Observable using the subscribe method from rxjs
	courses$:Observable<Course[]>;
	displayedColumns: string[] = ['name', 'category', 'actions'];
	
	onAddCourse(course:Course) {
		this.router.navigate(['new'], {relativeTo: this.route})
	}

	onEditCourse(course:Course) {
		
	}
	onRemoveCourse(course:Course) {
		
	}
}
