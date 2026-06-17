package com.collection.serviceimple;

import java.lang.foreign.AddressLayout;
import java.util.ArrayList;
import java.util.List;

import com.collection.entity.Address;
import com.collection.entity.Student;
import com.collection.service.FetchService;

public class FetchServiceImple implements FetchService{
	
	@Override
	public void fetchStudent() {
		System.out.println("Name :"+s1.getName());
		System.out.println("Roll no.:"+s1.getRollno());
		System.out.println("Percentage :"+s1.getPer());
		System.out.println("Department: "+s1.getDept());
		System.out.println("Flat No.:"+a1.getFlatno());
		System.out.println("Area: "+a1.getArea());
		System.out.println("City: "+a1.getCity());
		System.out.println("Pin Code:"+a1.getPincode());
		System.out.println("State: "+a1.getState());
		System.out.println("Country: "+a1.getCountry());
		System.out.println(a1.toString());
		

	}

}
