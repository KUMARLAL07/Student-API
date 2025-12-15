package in.aman.com.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.aman.com.entity.Student;
@Service
public interface StudentService {

	
	public List<Student> getStudentlist();
	
	public Student geyStudentById(Integer sid);
	
	public Student addStudent(Student student);
	
}
