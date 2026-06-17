package com.sbi.login;

public class Data {
	public static void main(String[] args) {
		try {  //Business logic
			
			throw new Demo(); //Here we call Demo class Constructor
			//Maintenance
		} 
		
		catch (Demo e) {
			// TODO: handle exception
			e.display();  //Here we can access exception method as well as Demo class methods Also.
			e.show();
		}
		
		catch (ArithmeticException e) {
			// TODO: handle exception
		}
		
		catch (NullPointerException e) {
			// TODO: handle exception
		}
		
		catch (Exception e) {
			// TODO: handle exception
		}
	}
	
}
