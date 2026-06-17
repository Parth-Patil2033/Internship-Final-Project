package com.hashset.example;

import java.util.HashSet;

public class OrgTest {
		public static void main(String[] args) {
			
			Org o1 = new Org(101,"wipro","Pune");
			Org o2 = new Org(102,"IBM","Hyd");
			Org o3 = new Org(103,"Capgemini","Mumbai");
			
			HashSet<Org> h1=new HashSet<Org>();
			h1.add(o1);
			h1.add(o2);
			h1.add(o3);
			
			System.out.println(h1);
		}
}
