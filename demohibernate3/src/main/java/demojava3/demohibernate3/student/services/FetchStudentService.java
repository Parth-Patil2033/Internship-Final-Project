package demojava3.demohibernate3.student.services;

import java.util.List;

import demojava3.demohibernate3.entity.Student;

public interface FetchStudentService {
	List<Student> getStudents();
}
