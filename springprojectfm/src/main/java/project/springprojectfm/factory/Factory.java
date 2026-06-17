package project.springprojectfm.factory;

import project.springprojectfm.serviceimple.StudentDeleteServiceImple;
import project.springprojectfm.serviceimple.StudentFetchAllServiceImple;
import project.springprojectfm.serviceimple.StudentFetchServiceImple;
import project.springprojectfm.serviceimple.StudentSaveServiceImple;
import project.springprojectfm.serviceimple.StudentUpdateServiceImple;

public class Factory {
		public Factory(int value)
		{
			if(value==1)
				new StudentSaveServiceImple();
			if(value==2)
				new StudentUpdateServiceImple();
			if(value==3)
				new  StudentFetchServiceImple();;
			if(value==4)
				new StudentFetchAllServiceImple();
			if(value==5)
				new StudentDeleteServiceImple();
				
		}
		
}
