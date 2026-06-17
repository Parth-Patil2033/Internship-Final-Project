package com.sbi.test;

import com.sbi.service.CreateService;
import com.sbi.service.FetchService;
import com.sbi.serviceimmple.CreateServiceImple;
import com.sbi.serviceimmple.FetchServiceImple;

public class Test {
		public static void main(String[] args) {
			
			CreateService c1= new CreateServiceImple();
			c1.addEmployee();
			
			FetchService f1=new FetchServiceImple();
			f1.fetchEmployee();
			
			
		}
}
