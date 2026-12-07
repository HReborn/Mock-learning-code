import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'category',
})
export class CategoryPipe implements PipeTransform {
  transform(categoryVar: string): string {
    switch(categoryVar) {
		case 'back-end': return 'code';
		case 'front-end': return 'computer';
	}
	return 'home';
  }
}
