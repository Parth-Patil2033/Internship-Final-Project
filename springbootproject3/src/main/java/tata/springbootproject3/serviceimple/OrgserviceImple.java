package tata.springbootproject3.serviceimple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tata.springbootproject3.entity.Org;
import tata.springbootproject3.repository.OrgRepository;
import tata.springbootproject3.service.OrgService;
@Service
public class OrgserviceImple implements OrgService{
	@Autowired
	private OrgRepository orgRepository;

	public OrgserviceImple(OrgRepository orgRepository) {
		super();
		this.orgRepository = orgRepository;
	}

	public OrgserviceImple() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public List<Org> fetchData() {
		// TODO Auto-generated method stub
		return orgRepository.findAll();
	}

	@Override
	public Org fetchData(int id) {
		// TODO Auto-generated method stub
		return orgRepository.findById(id).get();
	}

	@Override
	public Org updateData(Org org, int id) {
			Org o1 = orgRepository.findById(id).get();

	        o1.setName(org.getName());
	        o1.setDepts(org.getDepts());

	        return orgRepository.save(o1);
	}

	@Override
	public Org saveData(Org org) {
		// TODO Auto-generated method stub
		 return orgRepository.save(org);
	}

	@Override
	public void deleteData(int id) {
		// TODO Auto-generated method stub
		orgRepository.deleteById(id);
	}

}
