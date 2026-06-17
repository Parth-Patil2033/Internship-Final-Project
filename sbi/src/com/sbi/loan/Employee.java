package com.sbi.loan;

public class Employee {
     private int id;
     private String name;
     static int salary;
     
     public Employee(){
      
    	  super();
     }
     static{
    	 
     }
     
     {
    	 
    	 
     }
     
     public int getId() {
		return id;
	}


	 public void setId(int id) {
		 this.id = id;
	 }


	 public String getName() {
		 return name;
	 }


	 public void setName(String name) {
		 this.name = name;
	 }


	 public static int getSalary() {
		 return salary;
	 }


	 public static void setSalary(int salary) {
		 Employee.salary = salary;
	 }


	 static void demo() {
    	 
     }
     
     public static void main(String[] args) {
    	 
    	Employee e1 = new Employee();
    	e1.setId(20);
    	e1.setName("ABC");
    	e1.setSalary(50000);
		
    	System.out.println("The Id is:"+e1.getId());
    	System.out.println("Name: "+e1.getName());
    	System.out.println("Salary: "+e1.getSalary());
    	
	}
     
     
     }
