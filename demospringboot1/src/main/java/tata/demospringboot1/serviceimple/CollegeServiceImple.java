package tata.demospringboot1.serviceimple;

import java.util.ArrayList;
import java.util.List;

import tata.demospringboot1.entity.College;
import tata.demospringboot1.entity.Dept;
import tata.demospringboot1.service.CollegeService;

public class CollegeServiceImple implements CollegeService{

	@Override
	public List<College> fetchColleges() {
		
		DeptServiceImple dt = new DeptServiceImple();
		List<Dept> allDepts=dt.fetchDepts();
		
		College c1 = new College(1001, "KBPCOES", "Satara", allDepts);
		
		List<College> col1 = new ArrayList<College>();
		col1.add(c1);
		
		return col1;
	}
		
}
