package tata.springbootproject1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import tata.springbootproject1.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Integer>{

}
