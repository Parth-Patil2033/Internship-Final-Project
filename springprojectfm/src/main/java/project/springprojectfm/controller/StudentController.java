package project.springprojectfm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.weaving.DefaultContextLoadTimeWeaver;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import project.springprojectfm.entity.Student;
import project.springprojectfm.repository.StudentRepository;
import project.springprojectfm.serviceimple.StudentDeleteServiceImple;
import project.springprojectfm.serviceimple.StudentFetchAllServiceImple;
import project.springprojectfm.serviceimple.StudentFetchServiceImple;
import project.springprojectfm.serviceimple.StudentSaveServiceImple;
import project.springprojectfm.serviceimple.StudentUpdateServiceImple;

@RestController
@RequestMapping("/Student")
public class StudentController {
		private final StudentRepository studentRepository;

		@Autowired
		private StudentSaveServiceImple studentSaveServiceImple;
		
		@Autowired
		private StudentUpdateServiceImple studentUpdateServiceImple;
		
		@Autowired
		private StudentFetchServiceImple studentFetchServiceImple;
		
		@Autowired
		private StudentFetchAllServiceImple studentFetchAllServiceImple;
		
		@Autowired
		private StudentDeleteServiceImple studentDeleteServiceImple;

		StudentController(StudentRepository studentRepository) {
			this.studentRepository = studentRepository;
		}
		
		@PostMapping("/saveStudent")
		public ResponseEntity<Student> savestudentData(@RequestBody Student student)
		{	
			Student s1 = studentSaveServiceImple.saveData(student);
			return new ResponseEntity<Student>(s1,HttpStatus.CREATED);
			
		}
		
		@PutMapping("/updateStudent/{id}")
		public ResponseEntity<Student> updateStudentData(@RequestBody Student student, @PathVariable int id)
		{	
			Student s1 = studentUpdateServiceImple.updateData(student, id);
			return new ResponseEntity<Student>(s1,HttpStatus.CREATED);
			
		}
		
		@DeleteMapping("/deleteStudent/{id}")
		public ResponseEntity<String> deleteStudentData(@PathVariable int id)
		{	
			studentDeleteServiceImple.deleteData(id);
			return new ResponseEntity<String>("Student Data Deleted",HttpStatus.OK);
			
		}
		
		@GetMapping("/single/{id}")
		public ResponseEntity<Student> StudentsingleData(@PathVariable int id)
		{	
			Student s1 = studentFetchServiceImple.fetchData(id);
			return new ResponseEntity<Student>(s1,HttpStatus.OK);
			
		}
		
		@GetMapping("/AllStudentData")
		public ResponseEntity<List<Student>> allStudentdata()
		{
			List<Student> l1=studentFetchAllServiceImple.fetchallData();
			return new ResponseEntity<List<Student>>(l1,HttpStatus.OK);
		}
}
