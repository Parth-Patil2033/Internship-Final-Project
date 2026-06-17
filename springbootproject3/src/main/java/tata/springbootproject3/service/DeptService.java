package tata.springbootproject3.service;

import java.util.List;


import tata.springbootproject3.entity.Dept;

public interface DeptService {
		
		List<Dept> fetchData();

	    Dept fetchData(int id);

	    Dept updateData(Dept dept, int id);

	    Dept saveData(Dept dept);

	    void deleteData(int id);
}
