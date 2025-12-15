package in.aman.com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.aman.com.entity.Student;
import in.aman.com.service.StudentService;

@RestController
public class StudentController {
	@Autowired
	private StudentService service;

	@GetMapping("/student")
	public List<Student> getstudentlist() {

		return this.service.getStudentlist();
	}

	@GetMapping("/student/{sid}")
	public Student getstudentbyid(@PathVariable String sid) {

		return this.service.geyStudentById(Integer.parseInt(sid));
	}

	@PostMapping("/student")
	public Student addstudent(@RequestBody Student student) {

		return this.service.addStudent(student);
	}

}
