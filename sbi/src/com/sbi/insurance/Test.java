package com.sbi.insurance;

import java.security.PublicKey;

public class Test {
	public static void main(String[] args) {
		 Demo d1 = new Demo();
		 String s=d1.display("Ram");
		 System.out.println(s);
		 int y=d1.data(25);
		 System.out.println(y);
		 
		 Demo ddDemo=d1.getData(d1);
		 System.out.println(ddDemo);
		}
	}



