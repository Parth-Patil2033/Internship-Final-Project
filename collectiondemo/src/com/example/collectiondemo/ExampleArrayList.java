package com.example.collectiondemo;

import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ExampleArrayList {
	public static void main(String[] args) {
		ArrayList a1= new ArrayList();
		a1.add(10);
		a1.add(45);
		a1.add(true);
		a1.add(10.5f);
		a1.add("ABC");
		a1.add("Max");
		
		System.out.println(a1);
		
		
	}

}

//Java Hierarchy :
//		Iterable i1 = new ArrayList();
		//	Here we create reference of parent and call constructor of child .so we can access all Iterable methods here.not arrayList. 	
//		Collection c1 = new ArrayList();
		//	Here we create reference of parent and call constructor of child .so we can access all Collection methods here.not arrayList.	
//		List l1 = new ArrayList();
		//	Here we create reference of parent and call constructor of child .so we can access all List methods here.not arrayList.	
//		AbstractCollection a1 = new ArrayList();
		//	Here we create reference of parent and call constructor of child .so we can access all AbstractCollection methods here.not arrayList.	
//		AbstractList aa1 = new ArrayList();
		//	Here we create reference of parent and call constructor of child .so we can access all AbstractList methods here.not arrayList.	
//		ArrayList aa2 = new ArrayList();
		// Here we can create object of ArrayList , so Now we can access all ArrayList Methods Here.



   