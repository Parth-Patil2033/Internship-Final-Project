package com.flipkart.demo2;

public class Demo {
		
		final static int a=10;//In class level ,whenever we are defining final at level,
					  // we need to give the value at that particular line.
					// make the final variable as static.
		void display() {
			
			final int x;
			x=50;
			System.out.println(x);
			//At Method level we can initialize final and after that we need to give value.
			
		}
		
		public static void main(String[] args) {
			Demo d1 = new Demo();
			d1.display();
		}
		
}				
