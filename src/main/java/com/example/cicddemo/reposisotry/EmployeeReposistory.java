package com.example.cicddemo.reposisotry;

import com.example.cicddemo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeReposistory extends JpaRepository<Employee,Long> {

}
