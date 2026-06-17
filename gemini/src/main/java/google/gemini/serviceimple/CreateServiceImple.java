package google.gemini.serviceimple;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import google.gemini.entity.Address;
import google.gemini.entity.Employee;
import google.gemini.entity.Org;
import google.gemini.service.CreateService;

public class CreateServiceImple implements CreateService{
	
	List<Employee> l1= new ArrayList<Employee>();
	Employee e1 = new Employee();
	Address a1= new Address();
	Org o1=new Org();
	Scanner sc = new Scanner(System.in);
	
	@Override
	public void addEmployee() {
		System.out.println("Enter ID: ");
		e1.setId(sc.nextInt());
		
		System.out.println("Enter Name: ");
		e1.setName(sc.next());
		
		System.out.println("Enter dept: ");
		e1.setDept(sc.next());
		
		System.out.println("Enter Address Details");
		
		System.out.println("Enter Flat No.: ");
		a1.setFlatno(sc.nextInt());
		
		System.out.println("Enter Area: ");
		a1.setArea(sc.next());
		
		System.out.println("Enter city: ");
		a1.setCity(sc.next());
		
		System.out.println("Enter PINCODE: ");
		a1.setPincode(sc.nextInt());
		
		e1.setAddress(a1);
		
		System.out.println("Enter Organization Details");
		
		System.out.println("Enter reg No.: ");
		o1.setRegno(sc.nextInt());
		
		System.out.println("Enter Org Name: ");
		o1.setOrg_address(sc.next());
		
		System.out.println("Enter org Address: ");
		o1.setOrg_address(sc.next());
		
		e1.setOrg(o1);
		
		l1.add(e1);
		System.out.println(l1);
		
	}

	@Override
	public void removeEmployee() {
		 
		l1.remove(0);
		
	}

	@Override
	public void fetchEmployee() {
		System.out.println("Employee Details");
		System.out.println("ID is :"+e1.getId());
		System.out.println("Name is: "+e1.getName());
		System.out.println("Department is:"+e1.getDept());
		System.out.println("Address Details");
		System.out.println("Flat No is: "+a1.getFlatno());
		System.out.println("Area is:"+a1.getArea());
		System.out.println("city is:"+a1.getCity());
		System.out.println("PinCode is:"+a1.getPincode());
		System.out.println("Organisation Details");
		System.out.println("reg No. is: "+o1.getRegno());
		System.out.println("Name is :"+o1.getName());
		System.out.println("Org Address is:"+o1.getOrg_address());
		
	}

	@Override
	public void removeAll() {
		
		l1.removeAll(l1);
		
	}

}
