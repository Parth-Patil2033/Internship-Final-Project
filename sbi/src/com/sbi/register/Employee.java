package com.sbi.register;

public class Employee {
    private int id = 100;
    private String name = "joe";
    
    public void getData(int a,String b)
    {
    	id=a;
    	name=b;
    }
    
    public void displayData()
    {
    	System.out.println("Id is: "+id);
    	System.out.println("Name is: "+name);
    }
}
