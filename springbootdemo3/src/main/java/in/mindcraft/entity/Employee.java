package in.mindcraft.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
public class Employee {

    @Id
    @Positive(message = "ID must be positive")
    private int id;

    @NotBlank(message = "Name cannot be blank")
    @Size(min = 2, max = 50,
          message = "Name must be between 2 and 50 characters")
    private String name;

    @Positive(message = "Salary must be greater than zero")
    private double salary;

    public Employee() {
    }

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}