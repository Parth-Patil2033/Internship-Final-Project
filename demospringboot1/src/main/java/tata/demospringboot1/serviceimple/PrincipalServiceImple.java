package tata.demospringboot1.serviceimple;

import java.util.ArrayList;
import java.util.List;

import tata.demospringboot1.entity.College;
import tata.demospringboot1.entity.Principal;
import tata.demospringboot1.service.PrincipalService;

public class PrincipalServiceImple implements PrincipalService{

	@Override
	public List<Principal> fetchPrincipals() {
		
		CollegeServiceImple cs = new CollegeServiceImple();
		
		List<College> col1 = cs.fetchColleges();
		College c1 = col1.get(0);
		
		Principal p1 = new Principal();
		p1.setId(61);
		p1.setName("Dr. AC Attar");
		p1.setCity("satara");
		p1.setSalary(95000);
		p1.setCollege(c1);
		
		List<Principal> pl1 = new ArrayList<Principal>();
		pl1.add(p1);
		
		return pl1;
	}

}
