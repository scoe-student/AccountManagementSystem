package ui;

import java.util.*;
import dao.EmployeeDao;
import model.Employee;

public class EmployeeUi {
    private static final Scanner sc = new Scanner(System.in);
    private static final EmployeeDao employeeDAO = new EmployeeDao();

    public static void showEmployeeMenu() {
        while (true) {
            System.out.println("\n===== EMPLOYEE MENU =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Delete Employee");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewEmployees();
                    break;
                case 3:
                    deleteEmployee();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void addEmployee() {
        try {
            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter role: ");
            String role = sc.nextLine();

            System.out.print("Enter salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter status (Active/Inactive): ");
            String status = sc.nextLine();

            Employee e = new Employee(0, name, role, salary, status);
            employeeDAO.addEmployee(e);

            System.out.println("✅ Employee added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void viewEmployees() {
        try {
            List<Employee> list = employeeDAO.getAllEmployees();
            if (list.isEmpty()) {
                System.out.println("No employees found!");
                return;
            }
            System.out.println("\n--- Employee List ---");
            for (Employee e : list) {
                System.out.println(e);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void deleteEmployee() {
        try {
            System.out.print("Enter employee ID to delete: ");
            int id = sc.nextInt();
            sc.nextLine();
            employeeDAO.deleteEmployee(id);
            System.out.println("🗑️ Employee deleted successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

	public static void showEmployeeMenu1() {
		// TODO Auto-generated method stub
		
	}
}
