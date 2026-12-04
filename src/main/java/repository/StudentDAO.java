package repository;

import model.Student;

import java.util.HashMap;
import java.util.Map;

public class StudentDAO implements StudentRepository {
	private final Map<Integer, Student> students = new HashMap<>();

	@Override
	public void save(int id, String name, int age) {
		students.put(id, new Student(id, name, age));
	}

	@Override
	public Student getStudent(int id) {
		return students.get(id);
	}

	@Override
	public Student getStudent(String name) {
		return students.values().stream()
				.filter(student -> student.getName().equals(name))
				.findFirst()
				.orElse(null);
	}
}