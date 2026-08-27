package in.mindcraft.services;

import java.util.List;

import org.springframework.stereotype.Service;

import in.mindcraft.entity.Employee;
import in.mindcraft.repository.EmployeeRepository;

@Service
public class EmployeeServices {

    private EmployeeRepository employeeRepository;

    public EmployeeServices(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(int id) {
        return employeeRepository.findById(id).orElse(null);
    }

    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(int id, Employee updatedEmployee) {

        Employee existingEmployee =
                employeeRepository.findById(id).orElse(null);

        if (existingEmployee != null) {

            existingEmployee.setName(updatedEmployee.getName());
            existingEmployee.setSalary(updatedEmployee.getSalary());

            return employeeRepository.save(existingEmployee);
        }

        return null;
    }

    public boolean deleteEmployee(int id) {

        if (employeeRepository.existsById(id)) {

            employeeRepository.deleteById(id);
            return true;
        }

        return false;
    }
}