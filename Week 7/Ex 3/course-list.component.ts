import { Component } from '@angular/core';

@Component({
  selector: 'app-course-list',
  templateUrl: './course-list.component.html',
  styleUrls: ['./course-list.component.css']
})
export class CourseListComponent {

  courses = [
    { id: 1, name: 'Angular' },
    { id: 2, name: 'Java' },
    { id: 3, name: 'SQL' }
  ];

}