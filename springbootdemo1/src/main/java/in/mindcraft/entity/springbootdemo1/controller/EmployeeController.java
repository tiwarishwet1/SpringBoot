package in.mindcraft.entity.springbootdemo1.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.mindcraft.entity.springbootdemo1.Employee;

@RestController
public class EmployeeController {

    List<Employee> employeeList = new ArrayList<>();

    // Sample employee data
    public EmployeeController() {

        employeeList.add(
            new Employee(101, "Shwet Tiwari", 50000)
        );

        employeeList.add(
            new Employee(102, "Rahul Sharma", 60000)
        );

        employeeList.add(
            new Employee(103, "Amit Kumar", 70000)
        );
    }

    // GET - Get all employees
    @GetMapping("/employee")
    public List<Employee> getAllEmployees() {
        return employeeList;
    }

    @GetMapping("/employee/{id}")
    public Employee getEmployeeById(@PathVariable int id) {

        for (Employee emp : employeeList) {

            if (emp.getId() == id) {
                return emp;
            }
        }

        return null;
    }

    // POST - Add employee
    @PostMapping("/employee")
    public Employee addEmployee(@RequestBody Employee employee) {

        employeeList.add(employee);

        return employee;
    }

    @PutMapping("/employee/{id}")
    public Employee updateEmployee(
            @PathVariable int id,
            @RequestBody Employee employee) {

        for (Employee emp : employeeList) {

            if (emp.getId() == id) {

                emp.setName(employee.getName());
                emp.setSalary(employee.getSalary());

                return emp;
            }
        }

        return null;
    }

    @DeleteMapping("/employee/{id}")
    public String deleteEmployee(@PathVariable int id) {

        for (Employee emp : employeeList) {

            if (emp.getId() == id) {

                employeeList.remove(emp);

                return "Employee deleted successfully";
            }
        }

        return "Employee not found";
    }
}