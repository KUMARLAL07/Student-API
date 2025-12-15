package in.aman.com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Student {

	@Id
	private Integer sid;
	
	public Student(Integer sid, String sname, String course) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.course = course;
	}

	private String sname;
	
	private String course;
	
	
}
