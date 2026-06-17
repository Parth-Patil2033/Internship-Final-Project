package com.example.demo;
//We use the single threading in our previous program that executes the sequentially.
public class Test {
		public static void main(String[] args) throws InterruptedException {
			Demo d1=new Demo();
			Demo d2=new Demo();
			
			d1.display();
			d1.demo();
			d2.display();
			d2.demo();
			
			System.out.println(d1.getName());//Here we get the output as the Thread-0
			System.out.println(d2.getName());//Here we get the output as the Thread-1
			                                 //Which shows the multi-threading
		}
}
