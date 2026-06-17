package google.aimode.test;

import java.io.IOException;
import java.sql.SQLException;

import google.aimode.service.EmployeeVerify;
import google.aimode.serviceimple.EmployeeVerifyImple;

public class Test {
	public static void main(String[] args) throws SQLException, IOException {
		EmployeeVerify e2=new EmployeeVerifyImple();
		e2.verifyEmployee();
	}
}
