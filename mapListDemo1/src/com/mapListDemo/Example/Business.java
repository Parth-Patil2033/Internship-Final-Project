package com.mapListDemo.Example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Business {
	
	public void data()
	{
		//Subject
		//CSE
		Subject s1=new Subject(1,"Java");
		Subject s2=new Subject(2,"Blockchain");
		
		List<Subject> sub1= new ArrayList<Subject>();
		sub1.add(s1);
		sub1.add(s2);
		
		//Mech
		Subject s3=new Subject(3,"Fluid Mechanics");
		Subject s4=new Subject(4,"Thermodynamics");
		
		List<Subject> sub2 = new ArrayList<Subject>();
		sub2.add(s3);
		sub2.add(s4);
		
		//Civil
		Subject s5=new Subject(5,"foundational sciences");
		Subject s6=new Subject(6,"structural analysis");
		
		List<Subject> sub3 =new ArrayList<Subject>();
		sub3.add(s5);
		sub3.add(s6);
		
		//ENTC
		Subject s7=new Subject(7,"Electronic Devices ");
		Subject s8=new Subject(8,"IoT");
		
		List<Subject> sub4 = new ArrayList<Subject>();
		sub4.add(s7);
		sub4.add(s8);
		
		//CSE
		Subject s9=new Subject(9,"Python");
		Subject s10=new Subject(10,"Deep Learning");
		
		List<Subject> sub5 = new ArrayList<Subject>();
		sub5.add(s9);
		sub5.add(s10);
		
		//AI
		Subject s11 = new Subject(11,"Machine Learning");
		Subject s12 = new Subject(12,"Deep Learning");
		
		List<Subject> sub6 = new ArrayList<Subject>();
		sub6.add(s11);
		sub6.add(s12);
		
		
		//Student
		
		//Student CSE
		Student st1 = new Student(21,"Parth","Karad",sub1);
		Student st2 = new Student(22,"Onkar","satara",sub1);
		
		List<Student> stu1 = new ArrayList<Student>();
		stu1.add(st1);
		stu1.add(st2);
		
		//Student Mech
		Student st3 = new Student(31,"Sushant","Vita",sub2);
		Student st4 = new Student(32,"Abhi","satara",sub2);
		
		List<Student> stu2 = new ArrayList<Student>();
		stu2.add(st3);
		stu1.add(st4);
		
		//Student civil
		Student st5= new Student(41,"Badal","Mumbai",sub3);
		Student st6= new Student(42,"Max","Delhi",sub3);
		
		List<Student> stu3= new ArrayList<Student>();
		stu3.add(st5);
		stu3.add(st6);
		
		
		//Student ENTC
		Student st7= new Student(51,"jay","pune",sub4);
		Student st8= new Student(52,"Tim","Navi Mumbai",sub4);
		
		List<Student> stu4=new ArrayList<Student>();
		stu4.add(st7);
		stu4.add(st8);
		
		//Student CSE
		Student st9 = new Student(61,"Ajay","Hyd",sub5);
		Student st10 = new Student(62,"Ram","Thane",sub5);
		
		List<Student> stu5 = new ArrayList<Student>();
		stu5.add(st9);
		stu5.add(st10);
		
		//Student AI
		Student st11 = new Student(71,"Rahul","Nashik",sub6);
		Student st12 = new Student(72,"Dipak","Chiplun",sub6);
		
		List<Student> stu6 = new ArrayList<Student>();
		stu6.add(st11);
		stu6.add(st12);
		
		
		
		//Teacher 
		//CSE
		Teacher t1 = new Teacher(101,"Monika Sonmale",40000,sub1);
		Teacher t2 = new Teacher(102,"Manoj Rathod",45000,sub1);
		
		List<Teacher> tea1 = new ArrayList<Teacher>();
		tea1.add(t1);
		tea1.add(t2);
		
		//Mech
		Teacher t3 = new Teacher(103,"Alok kadam",40000,sub2);
		Teacher t4 = new Teacher(104,"Jyoti Mohite",35000,sub2);
		
		List<Teacher> tea2 = new ArrayList<Teacher>();
		tea2.add(t3);
		tea2.add(t4);
		
		//Civil
		Teacher t5 = new Teacher(105,"Arun Pawar",47000,sub3);
		Teacher t6 = new Teacher(106,"Meena Kulkarni",55000,sub3);
		
		List<Teacher> tea3 = new ArrayList<Teacher>();
		tea3.add(t5);
		tea3.add(t6);
		
		//Entc
		Teacher t7 = new Teacher(107,"Nilesh Patil",15000,sub4);
		Teacher t8 = new Teacher(108,"shubham kadam",24000,sub4);
		
		List<Teacher> tea4 = new ArrayList<Teacher>();
		tea4.add(t7);
		tea4.add(t8);
		
		//CSE
		Teacher t9 = new Teacher(109,"Vaibhav Bhosale",42000,sub5);
		Teacher t10 = new Teacher(110,"Priya Jadhav",55000,sub5);
		
		List<Teacher> tea5 = new ArrayList<Teacher>();
		tea5.add(t9);
		tea5.add(t10);
		
		//AI
		Teacher t11 = new Teacher(111,"Mahesh Shinde",25000,sub6);
		Teacher t12 = new Teacher(112,"Nikita Barge",65000,sub6);
		
		List<Teacher> tea6 = new ArrayList<Teacher>();
		tea6.add(t11);
		tea6.add(t12);
		
		//Hod
		Hod h1 =new Hod(201,"Ganesh Dangat","satara",70000);
		Hod h2 =new Hod(202,"Kiran Patil","satara",60000);
		Hod h3 =new Hod(203,"Prashant Patil","Pune",75000);
		Hod h4 =new Hod(204,"Mayur Pawar","Pune",65000);
		Hod h5 =new Hod(205,"Dinesh Shinde","Kolhapur",80000);
		Hod h6 =new Hod(206,"Aditya kale","Kolhapur",55000);
		
		//Principal
		Principal p1 = new Principal(25,"Ajit Jadhav","Satara",80000);
		Principal p2 = new Principal(35,"Shailesh Thorat","Pune",85000);
		Principal p3 = new Principal(45,"Priya Shinde","Kolhapur",90000);
		
		//Dept
		Dept d1 = new Dept(151,"CSE",stu1,h1,tea1);
		Dept d2 = new Dept(152,"Mech",stu2,h2,tea2);
		
		List<Dept> dept1 = new ArrayList<Dept>();
		dept1.add(d1);
		dept1.add(d2);
		
		Dept d3 = new Dept(251,"Civil",stu3,h3,tea3);
		Dept d4 = new Dept(252,"ENTC",stu4,h4,tea4);
		
		List<Dept> dept2 = new ArrayList<Dept>();
		dept2.add(d3);
		dept2.add(d4);
		
		Dept d5 = new Dept(351,"CSE",stu5,h5,tea5);
		Dept d6 = new Dept(352,"AI",stu6,h6,tea6);
		
		List<Dept> dept3 = new ArrayList<Dept>();
		dept3.add(d5);
		dept3.add(d6);
		
		//Dean
		
		Dean dd1 = new Dean(111,"Rohan Pawar","satara",90000);
		Dean dd2 = new Dean(221,"Rohit Patil","Pune",80000);
		Dean dd3 = new Dean(331,"Jitesh Sharma","Kolhapur",95000);
		
		
		//Colleges
		
		College cc1 = new College(1001,"KBPCOES",null,dept1,p1);
		
		List<College> clg1 = new ArrayList<College>();
		clg1.add(cc1);
		
		College cc2 = new College(1011,"PCCOE",null,dept2,p2);
		
		List<College> clg2 = new ArrayList<College>();
		clg2.add(cc2);
		
		College cc3 = new College(1021,"ADCOE",null,dept3,p3);
		
		List<College> clg3 = new ArrayList<College>();
		clg3.add(cc3);
		
		
		//University
		University uu1 = new University(1023, "DBATU", dd1, clg1);
		University uu2 = new University(1025, "SPPU", dd2, clg2);
		University uu3 = new University(1027, "Shivaji University", dd3, clg3);
			
		cc1.setUniversity(uu1);
		cc2.setUniversity(uu2);
		cc3.setUniversity(uu3);
		
		Map<Integer, University> m1 = new HashMap<Integer, University>();
		m1.put(1, uu1);
		m1.put(2, uu2);
		m1.put(3, uu3);
		
		for(Map.Entry<Integer, University> m:m1.entrySet())
		{
			System.out.println(m.getKey()+""+m.getValue());
		}
	}
}
