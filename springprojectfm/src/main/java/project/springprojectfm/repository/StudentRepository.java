package project.springprojectfm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import project.springprojectfm.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer>{

}
