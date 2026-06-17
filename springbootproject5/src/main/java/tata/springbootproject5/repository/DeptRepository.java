package tata.springbootproject5.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tata.springbootproject5.entity.Dept;
@Repository
public interface DeptRepository extends JpaRepository<Dept, Integer>{
	
	Dept findByDid(int id);
	Dept findByName(String name);
	void deleteByName(String name);
}
