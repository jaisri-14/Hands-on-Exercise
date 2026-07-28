import { Component } from '@angular/core';
import { FormBuilder, ReactiveFormsModule } from '@angular/forms';

@Component({
  selector: 'app-reactive-enrollment-form',
  templateUrl: './reactive-enrollment-form.component.html',
  styleUrls: ['./reactive-enrollment-form.component.css']
})
export class ReactiveEnrollmentFormComponent {

  enrollForm = this.fb.group({
    studentName: ['']
  });

  constructor(private fb: FormBuilder) {}

  onSubmit() {
    console.log(this.enrollForm.value);
  }

}