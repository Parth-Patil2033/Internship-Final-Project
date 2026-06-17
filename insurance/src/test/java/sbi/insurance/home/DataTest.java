package sbi.insurance.home;

import static org.junit.Assert.assertEquals;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class DataTest {

	Data d1 = new Data();
	@BeforeClass
	public static void beforeClassTest()
	{
		System.out.println("Before Class");
	}
	@AfterClass
	public static void afterClassTest()
	{
		System.out.println("after Class");
	}
	@Before
	public void Display() {
		System.out.println("Before every test case logic");
	}
	@After
	public void afterTest() {
		System.out.println("After every test case logic");
	}
	@Test
	public void getDataTest()
	{
		int actual=100;
		int expected=d1.getData(500);
		assertEquals(actual,expected);
	}
	@Test
	public void getString()
	{
		String  actual="Pune";
		String expected="Pune";
		assertEquals(actual,expected);
		
	}
	
	@Test
	public void getBoolean() {
		
		Boolean actual =true;
		Boolean expected = true;
		assertEquals(actual,expected);
		
	}
	
}
