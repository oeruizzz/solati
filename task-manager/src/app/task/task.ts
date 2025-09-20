import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { TaskService, Task } from '../services/task.service';
import { title } from 'process';

@Component({
  selector: 'app-task',
  standalone: true,
  imports: [CommonModule, FormsModule, ReactiveFormsModule],
  templateUrl: './task.html',
  styleUrls: ['./task.css']
})
export class TaskComponent implements OnInit {
  tasks: Task[] = [];
  newTask = '';
  taskForm: FormGroup;
  isNewTask: boolean = true;


  constructor(private taskService: TaskService, private fb: FormBuilder) {
    this.taskForm = this.fb.group({
      id: [''],
      title: ['', Validators.required],
      description: [''],
      status: ['', Validators.required]
    });
  }

  ngOnInit() {
    this.loadTasks();
  }

  loadTasks() {
    this.taskService.getTasks().subscribe({
      next: (data) => (this.tasks = data, console.log(data)),
      error: (err) => console.error('Error cargando tareas:', err)
    });

    console.log("tareas: ", this.tasks)
  }

  addTask() {

    if (this.isNewTask) {
      if (this.taskForm.valid) {
        console.log('Tarea agregada:', this.taskForm.value);
        this.taskService.addTask(this.taskForm.value).subscribe({
          next: (savedTask) => {
            this.tasks.push(savedTask);
            this.newTask = '';
          },
          error: (err) => console.error('Error agregando tarea:', err)
        });
      } else {
        console.warn('Formulario inválido');
      }
    } else {
      if (this.taskForm.valid) {
        this.taskService.updateTask(this.taskForm.get('id')?.value, this.taskForm.value).subscribe({
          next: (updatedTask) => {
            this.isNewTask = true;
            this.taskForm.reset();
            this.loadTasks();
          },
          error: (err) => console.error('Error actualizando tarea:', err)
        });
      } else {
        console.warn('Formulario inválido');
      }
    }

    
  }

  toggleTask(task: any) {
    task.showDescription = !task.showDescription;
  }

  updateTask(task: Task) {
    this.isNewTask = false;

    this.taskForm.setValue({
      id: task.id,
      title: task.title,
      description: task.description,
      status: task.status
    });
  }

  deleteTask(task: Task) {
    this.taskService.deleteTask(task);
    setTimeout(() => {
      this.loadTasks();
    }, 1000);
  }
}