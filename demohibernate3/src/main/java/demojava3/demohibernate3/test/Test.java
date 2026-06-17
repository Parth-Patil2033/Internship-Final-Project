package demojava3.demohibernate3.test;

import java.util.Scanner;

import javax.persistence.criteria.CriteriaBuilder.Case;

import demojava3.demohibernate3.college.services.CreateCollegeService;
import demojava3.demohibernate3.college.services.DeleteCollegeService;
import demojava3.demohibernate3.college.services.FetchCollegeService;
import demojava3.demohibernate3.college.services.UpdateCollegeService;
import demojava3.demohibernate3.college.servicesimple.CreateCollegeServiceImple;
import demojava3.demohibernate3.college.servicesimple.DeleteCollegeServiceImple;
import demojava3.demohibernate3.college.servicesimple.FetchCollegeServiceImple;
import demojava3.demohibernate3.college.servicesimple.UpdateCollegeServiceImple;
import demojava3.demohibernate3.dept.services.CreateDeptService;
import demojava3.demohibernate3.dept.services.DeleteDeptService;
import demojava3.demohibernate3.dept.services.FetchDeptService;
import demojava3.demohibernate3.dept.services.UpdateDeptService;
import demojava3.demohibernate3.dept.servicesimple.CreateDeptServiceImple;
import demojava3.demohibernate3.dept.servicesimple.DeleteDeptServiceImple;
import demojava3.demohibernate3.dept.servicesimple.FetchDeptServiceImple;
import demojava3.demohibernate3.dept.servicesimple.UpdateDeptServiceImple;
import demojava3.demohibernate3.principal.services.CreatePrincipalService;
import demojava3.demohibernate3.principal.services.DeletePrincipalService;
import demojava3.demohibernate3.principal.services.FetchPrincipalService;
import demojava3.demohibernate3.principal.services.UpdatePrincipalService;
import demojava3.demohibernate3.principal.servicesimple.CreatePrincipalServiceImple;
import demojava3.demohibernate3.principal.servicesimple.DeletePrincipalServiceImple;
import demojava3.demohibernate3.principal.servicesimple.FetchPrincipalServiceImple;
import demojava3.demohibernate3.principal.servicesimple.UpdatePrincipalServiceImple;
import demojava3.demohibernate3.student.services.CreateStudentService;
import demojava3.demohibernate3.student.services.DeleteStudentService;
import demojava3.demohibernate3.student.services.FetchStudentService;
import demojava3.demohibernate3.student.services.UpdateStudentService;
import demojava3.demohibernate3.student.servicesimple.CreateStudentServiceImple;
import demojava3.demohibernate3.student.servicesimple.DeleteStudentServiceImple;
import demojava3.demohibernate3.student.servicesimple.FetchStudentServiceImple;
import demojava3.demohibernate3.student.servicesimple.UpdateStudentServiceImple;
import demojava3.demohibernate3.subject.services.CreateSubjectService;
import demojava3.demohibernate3.subject.services.DeleteSubjectService;
import demojava3.demohibernate3.subject.services.FetchSubjectService;
import demojava3.demohibernate3.subject.services.UpdateSubjectService;
import demojava3.demohibernate3.subject.servicesimple.CreateSubjectServiceImple;
import demojava3.demohibernate3.subject.servicesimple.DeleteSubjectServiceImple;
import demojava3.demohibernate3.subject.servicesimple.FetchSubjectServiceImple;
import demojava3.demohibernate3.subject.servicesimple.UpdateSubjectServiceImple;
import demojava3.demohibernate3.teacher.services.CreateTeacherService;
import demojava3.demohibernate3.teacher.services.DeleteTeacherService;
import demojava3.demohibernate3.teacher.services.FetchTeacherService;
import demojava3.demohibernate3.teacher.services.UpdateTeacherService;
import demojava3.demohibernate3.teacher.servicesimple.CreateTeacherServiceImple;
import demojava3.demohibernate3.teacher.servicesimple.DeleteTeacherServiceImple;
import demojava3.demohibernate3.teacher.servicesimple.FetchTeacherServiceImple;
import demojava3.demohibernate3.teacher.servicesimple.UpdateTeacherServiceImple;

public class Test {
	public static void main(String[] args) {
		while(true) {
		System.out.println("*****College Management Operation*****");
		System.out.println("1.College");
		System.out.println("2.Principal");
		System.out.println("3.Department");
		System.out.println("4.Teacher");
		System.out.println("5.Student");
		System.out.println("6.Subject");
		System.out.println("Enter Your Chioce");
		
		Scanner sc = new Scanner(System.in);
		
		int choice = sc.nextInt();
		
		switch(choice)
		{
		case 1:
			System.out.println("College Data");
			System.out.println("1.Add College");
			System.out.println("2.Delete College");
			System.out.println("3.Fetch College");
			System.out.println("4.Update College");
			System.out.println("Enter Your Choice");
			
			int x = sc.nextInt();
			
			switch(x)
			{
			case 1:
				CreateCollegeService cc = new CreateCollegeServiceImple();
				cc.addCollege();
				break;
				
			case 2:
				DeleteCollegeService dc = new DeleteCollegeServiceImple();
				dc.deleteCollege(0);
				break;
				
			case 3:
				FetchCollegeService fc = new FetchCollegeServiceImple();
				fc.getsColleges();
				break;
				
			case 4:
				UpdateCollegeService uc = new UpdateCollegeServiceImple();
				uc.updateCollege(0);
				break;
			
			default:
				System.out.println("Invalid Input");
			}
			
		case 2:	
			System.out.println("Principal Data");
			System.out.println("1.Add Principal");
			System.out.println("2.Delete Principal");
			System.out.println("3.Fetch Principal");
			System.out.println("4.Update Employee");
			System.out.println("Enter Your Choice");
			
			int p = sc.nextInt();
			
			switch (p) {
			case 1:
				CreatePrincipalService cp = new CreatePrincipalServiceImple();
				cp.addPrincipal();
				break;
				
			case 2:
				DeletePrincipalService dp = new DeletePrincipalServiceImple();
				dp.deletePrincipal(0);
				break;
				
			case 3:
				FetchPrincipalService fp = new FetchPrincipalServiceImple();
				fp.grtPrincipals();
				break;
				
			case 4:
				UpdatePrincipalService up = new UpdatePrincipalServiceImple();
				up.updatePrincipal(0);
				break;
			default:
				System.out.println("Invalid Data");
			}
	
	    case 3:
	    	System.out.println("Department Data");
	    	System.out.println("1.Add Dept");
	    	System.out.println("2.Delete Dept");
	    	System.out.println("3.Fetch Dept");
	    	System.out.println("4.Update Dept");
	    	System.out.println("Enter Your Choice");
	    	
	    	int d = sc.nextInt();
	    	
	    	switch (d) {
			case 1:
				CreateDeptService cd =  new CreateDeptServiceImple();
				cd.addDept();
				break;
			case 2:
				DeleteDeptService dd = new DeleteDeptServiceImple();
				dd.deleteDept(0);
				break;
			case 3:
				FetchDeptService fd = new FetchDeptServiceImple();
				fd.getDepts();
				break;
			case 4:
				UpdateDeptService ud = new UpdateDeptServiceImple();
				ud.updateDept(0);
				break;
			default:
				System.out.println("Invalid Inputs");
			}
		
	    case 4:
	    	System.out.println("Teacher Data");
	    	System.out.println("1.Add Teacher");
	    	System.out.println("2.Delete Teacher");
	    	System.out.println("3.Fetch Teacher");
	    	System.out.println("4.Update Teacher");
	    	System.out.println("Enter Your Choice");
	    	
	    	int t = sc.nextInt();
	    	
	    	switch (t) {
			case 1:
				CreateTeacherService ct = new CreateTeacherServiceImple();
				ct.addTeacher();
				break;
			case 2:
				DeleteTeacherService dt = new DeleteTeacherServiceImple();
				dt.deleteTeacher(0);
				break;
			case 3:
				FetchTeacherService ft = new FetchTeacherServiceImple();
				ft.getsTeachers();
				break;
			case 4:
				UpdateTeacherService ut = new UpdateTeacherServiceImple();
				ut.updateTeacher(0);
				break;
			default:
				System.out.println("Invalid inputs");
			}
	    	
	    case 5:
	    	System.out.println("Student Data");
	    	System.out.println("1.Add Student");
	    	System.out.println("2.Delete Student");
	    	System.out.println("3.Fetch Student");
	    	System.out.println("4.Update Student");
	    	System.out.println("Enter Your Choice");
	    	
	    	int s = sc.nextInt();
	    	
	    	switch (s) {
			case 1:
				CreateStudentService cs = new CreateStudentServiceImple();
				cs.addStudent();
				break;
			case 2:
				DeleteStudentService ds = new DeleteStudentServiceImple();
				ds.deleteStudent(0);
				break;
			case 3:
				FetchStudentService fs = new FetchStudentServiceImple();
				fs.getStudents();
				break;
			case 4:
				UpdateStudentService us = new UpdateStudentServiceImple();
				us.updateStudent(0);
				break;
			default:
				System.out.println("Invalid Inputs");
			}
	    	
	    case 6:
	    	System.out.println("Subject Data");
	    	System.out.println("1.Add Subject");
	    	System.out.println("2.Delete Subject");
	    	System.out.println("3.Fetch Subject");
	    	System.out.println("4.Update Subject");
	    	System.out.println("Enter Your Choice");
	    	
	    	int sub = sc.nextInt();
	    	
	    	switch (sub) {
			case 1:
				CreateSubjectService cs1 = new CreateSubjectServiceImple();
				cs1.addSubject();
				break;
			case 2:
				DeleteSubjectService ds1 = new DeleteSubjectServiceImple();
				ds1.deleteSubject(0);
				break;
			case 3:
				FetchSubjectService fs1 = new FetchSubjectServiceImple();
				fs1.getSubjects();
				break;
			case 4:
				UpdateSubjectService us1 = new UpdateSubjectServiceImple();
				us1.updateSubject(0);
				break;
			default:
				System.out.println("Invalid Input");
			}
		}
	}
  }
}