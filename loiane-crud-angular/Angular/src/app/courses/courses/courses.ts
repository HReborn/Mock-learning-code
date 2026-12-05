import { Component } from '@angular/core';
import { MatTableModule } from '@angular/material/table';
import { Course } from '../model/course';

@Component({
  selector: 'app-courses',
  imports: [MatTableModule],
  templateUrl: './courses.html',
  styleUrl: './courses.scss',
})
export class Courses {
	courses:Course[] = [
		{_id: '1', name: 'Angular', category: 'Web'}
	];
	displayedColumns = ['name', 'category'];		
}
