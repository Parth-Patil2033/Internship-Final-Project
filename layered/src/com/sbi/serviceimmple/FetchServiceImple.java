package com.sbi.serviceimmple;

import java.lang.foreign.AddressLayout;

import com.sbi.entity.Address;
import com.sbi.entity.Employee;
import com.sbi.service.FetchService;

public class FetchServiceImple implements FetchService {
    Employee e1=new Employee();
    Address a1=new Address();
	@Override
	public void fetchEmployee() {
		System.out.println("ID id :"+e1.getId());
		System.out.println("Name is :"+e1.getName());
		System.out.println("Dept is :"+e1.getDept());
		System.out.println("Salary is: "+e1.getSalary());
		System.out.println("Flatno. is:"+a1.getFlatno());
		System.out.println("Area is:"+a1.getArea());
		System.out.println("City is: "+a1.getCity());
		System.out.println("PINCODE is:"+a1.getPincode());
		System.out.println(a1.toString());
	}

}
