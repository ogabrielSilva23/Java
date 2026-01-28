package Entities;

public class Employee {
    
private String Name;
private Double Salary;
private Integer Id;

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public Double getSalary() {
        return Salary;
    }

    public void setSalary(Double salary) {
        Salary = salary;
    }

    public Integer getId() {
        return Id;
    }

    public void setId(Integer id) {
        Id = id;
    }

    public void increaseSalary(double percentage) {
        Salary += Salary * percentage / 100.0;
    }
}
