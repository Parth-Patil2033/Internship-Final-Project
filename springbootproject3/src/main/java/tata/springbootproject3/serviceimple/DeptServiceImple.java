package tata.springbootproject3.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tata.springbootproject3.entity.Dept;
import tata.springbootproject3.repository.DeptRepository;
import tata.springbootproject3.service.DeptService;
@Service
public class DeptServiceImple implements DeptService{
	@Autowired
	private DeptRepository deptRepository;
	

	public DeptServiceImple(DeptRepository deptRepository) {
		super();
		this.deptRepository = deptRepository;
	}

	public DeptServiceImple() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public List<Dept> fetchData() {
		// TODO Auto-generated method stub
		return deptRepository.findAll();
	}

	@Override
	public Dept fetchData(int id) {
		// TODO Auto-generated method stub
		return deptRepository.findById(id).get();
	}

	@Override
	public Dept updateData(Dept dept, int id) {
			Dept d1 = deptRepository.findById(id).get();

	        d1.setName(dept.getName());
	        d1.setEmployees(dept.getEmployees());

	        return deptRepository.save(d1);
	}

	@Override
	public Dept saveData(Dept dept) {
		// TODO Auto-generated method stub
		return deptRepository.save(dept);
	}

	@Override
	public void deleteData(int id) {
		// TODO Auto-generated method stub
		 deptRepository.deleteById(id);
	}

}
