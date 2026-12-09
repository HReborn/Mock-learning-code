import { Injectable } from '@angular/core';
import { Course } from '../model/course';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { catchError, delay, first, of } from 'rxjs';
import { ErrorDialog } from '../../shared/components/error-dialog/error-dialog';
import { MatDialog } from '@angular/material/dialog';
import { ActivatedRoute, Router } from '@angular/router';

@Injectable({
  providedIn: 'root',
})
export class CoursesService {

	private readonly API = '/api/courses';
	constructor(
		private httpClient:HttpClient, 
		private errorDialog:MatDialog,
	) {}
	
	list() {
		return this.httpClient.get<Course[]>(this.API).pipe(
			first(),
			delay(5000),
			catchError((error:HttpErrorResponse) => {
				let errorMsg = 'Error loading courses.';

				if (error.status === 0) {
				  errorMsg = 'Unable to connect to the server. Please check your connection.';
				} else if (error.status === 404) {
				  errorMsg = '404 Courses not found.';
				} else if (error.error?.errormsg) {
				  errorMsg = error.error.errormsg;
				} else if (typeof error.error === 'string' && !error.error.trim().startsWith('<')) {
				  // Only use plain string if it is NOT raw HTML
				  errorMsg = error.error;
				}
				this.openDialogBoxOnError(errorMsg);
				
				// as i want to type the error because i know what type it will be because it's an http call, it is needed to return a new observable
				return of([]);
			}),
		);
	}
	
	openDialogBoxOnError(errorMsg: string) {
		this.errorDialog.open(ErrorDialog,
			{data: errorMsg}
		)
	}
}
