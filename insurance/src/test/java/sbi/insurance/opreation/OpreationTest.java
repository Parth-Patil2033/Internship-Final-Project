package sbi.insurance.opreation;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class OpreationTest {
	
	Opreation o1 = new Opreation();
	
	@Test
	public void addTest() {		
		int actual=25;
		int expected=o1.add(10,15);
		assertEquals(actual, expected);		
	}
	
	@Test
	public void subTest() {
		int actual=21;
		int expected=o1.sub(30, 9);
		assertEquals(actual, expected);
	}
	
	@Test
	public void multiTest() {
		int actual=50;
		int expected=o1.multi(25, 2);
		assertEquals(actual, expected);
	}
	
	@Test
	public void divTest() {
		float actual=2.f;
		float expected=o1.div(20.f, 10.f);
		assertEquals(actual, expected);
		
		
	}

}
