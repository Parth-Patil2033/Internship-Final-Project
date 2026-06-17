package tata.springbootproject3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tata.springbootproject3.entity.Dept;
@Repository
public interface DeptRepository extends JpaRepository<Dept, Integer>{

}
