package project.springprojectfm.factory;

import org.springframework.beans.factory.annotation.Autowired;

import project.springprojectfm.entity.Student;
import project.springprojectfm.serviceimple.StudentDeleteServiceImple;
import project.springprojectfm.serviceimple.StudentFetchAllServiceImple;
import project.springprojectfm.serviceimple.StudentFetchServiceImple;
import project.springprojectfm.serviceimple.StudentSaveServiceImple;
import project.springprojectfm.serviceimple.StudentUpdateServiceImple;

public class Factory {
	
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
	
	int value;
		public void FactoryMethod(Student student, int id)
		{
			if(value==1)
				new StudentSaveServiceImple().saveData(student);
			if(value==2)
				new StudentUpdateServiceImple().updateData(student, id);
			if(value==3)
				new  StudentFetchServiceImple().fetchData(id);
			if(value==4)
				new StudentFetchAllServiceImple().fetchallData();
			if(value==5)
				new StudentDeleteServiceImple().deleteData(id);
				
		}
		
}
