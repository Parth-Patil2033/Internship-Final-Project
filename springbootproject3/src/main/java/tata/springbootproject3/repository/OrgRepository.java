package tata.springbootproject3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tata.springbootproject3.entity.Org;
@Repository
public interface OrgRepository extends JpaRepository<Org, Integer>{

}
