package in.mindcraft.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.mindcraft.entity.Employee;

public interface EmployeeRepository
        extends JpaRepository<Employee, Integer> {

}