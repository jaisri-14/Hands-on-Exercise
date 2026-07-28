import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class CourseService {

  constructor() {}

  getCourses() {
    return [
      { id: 1, name: 'Angular' },
      { id: 2, name: 'Java' }
    ];
  }

}