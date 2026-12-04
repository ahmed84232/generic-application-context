package controller;

import model.Student;
import service.StudentService;

public class StudentController {
	private final StudentService studentService;

	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}

	public Student getStudent(int id) {
		return studentService.getStudent(id);
	}

	public Student getStudent(String name) {
		return studentService.getStudent(name);
	}

	public void saveStudent(int id, String name, int age) {
		studentService.save(id, name, age);
	}
}