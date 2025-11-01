
package model;

public class Employee {
    private int id;
    private String name;
    private String role;
    private double salary;
    private String status;

    // ✅ Constructor (used in EmployeeUI)
    public Employee(int id, String name, String role, double salary, String status) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.salary = salary;
        this.status = status;
    }

    // ✅ Default constructor (optional but useful)
    public Employee() {
    }

    // ✅ Getters and setters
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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // ✅ To print employee details easily
    @Override
    public String toString() {
        return "Employee [ID=" + id + ", Name=" + name + ", Role=" + role +
               ", Salary=" + salary + ", Status=" + status + "]";
    }
}

