package tata.springbootproject3.service;

import java.util.List;

import tata.springbootproject3.entity.Org;

public interface OrgService {
		
	List<Org> fetchData();

    Org fetchData(int id);

    Org updateData(Org org, int id);

    Org saveData(Org org);

    void deleteData(int id);

}
