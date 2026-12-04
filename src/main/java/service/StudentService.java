package service;

import model.Student;
import repository.StudentDAO;

public class StudentService {
	private final StudentDAO studentDAO;

	public StudentService(StudentDAO studentDAO) {
		this.studentDAO = studentDAO;
	}

	public Student getStudent(int id) {
		return studentDAO.getStudent(id);
	}

	public Student getStudent(String name) {
		return studentDAO.getStudent(name);
	}

	public void save(int id, String name, int age) {
		studentDAO.save(id, name, age);
	}
}