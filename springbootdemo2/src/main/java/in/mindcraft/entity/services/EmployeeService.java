package in.mindcraft.entity.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import in.mindcraft.entity.Employee;

@Service
public class EmployeeService {

    private List<Employee> employeeList = new ArrayList<>();

    // Sample data
    public EmployeeService() {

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

    // GET all employees
    public List<Employee> getAllEmployees() {

        return employeeList;
    }

    // GET employee by ID
    public Employee getEmployeeById(int id) {

        for (Employee emp : employeeList) {

            if (emp.getId() == id) {
                return emp;
            }
        }

        return null;
    }

    // POST employee
    public Employee addEmployee(Employee employee) {

        employeeList.add(employee);

        return employee;
    }

    // PUT employee
    public Employee updateEmployee(int id, Employee employee) {

        for (Employee emp : employeeList) {

            if (emp.getId() == id) {

                emp.setName(employee.getName());
                emp.setSalary(employee.getSalary());

                return emp;
            }
        }

        return null;
    }

    // DELETE employee
    public String deleteEmployee(int id) {

        for (Employee emp : employeeList) {

            if (emp.getId() == id) {

                employeeList.remove(emp);

                return "Employee deleted successfully";
            }
        }

        return "Employee not found";
    }
}