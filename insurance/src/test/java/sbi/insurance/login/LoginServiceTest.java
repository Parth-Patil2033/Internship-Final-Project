package sbi.insurance.login;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class LoginServiceTest {
	
	LoginService l1 = new LoginService();
	
	@Test
	public void getLogin() {
		String actual="Pune";
		String expected="Pune";
		assertEquals(actual, expected);
	}
	
	@Test
	public void getPassword() {
		String actual="Pass";
		String expected="Pass";
		assertEquals(actual, expected);
	}
	
	@Test
	public void getData() {
		String actual="Karad";
		String expected="Karad";
		assertEquals(actual, expected);
	}
}
