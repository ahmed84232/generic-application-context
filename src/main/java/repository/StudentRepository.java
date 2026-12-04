package repository;

import model.Student;

public interface StudentRepository {
	void save(int id, String name, int age);

	Student getStudent(int id);

	Student getStudent(String name);
}