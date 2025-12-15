package in.aman.com.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import in.aman.com.entity.Student;
import in.aman.com.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

	List<Student> list;

	public StudentServiceImpl() {
		list = new ArrayList<>();
		list.add(new Student(105, "Amit", "JAva"));
		list.add(new Student(205, "Aman", "JAva"));
		list.add(new Student(305, "Kishan", "Testing"));
		list.add(new Student(405, "Chandan", "SpringBoot"));
	}

	@Override
	public List<Student> getStudentlist() {

		return list;
	}

	@Override
	public Student geyStudentById(Integer sid) {
		Student s = null;

		for (Student student : list) {
			if (student.getSid() == sid) {
				s = student;
				break;
			}
		}

		return s;
	}

	@Override
	public Student addStudent(Student student) {
		list.add(student);
		return null;
	}

}
