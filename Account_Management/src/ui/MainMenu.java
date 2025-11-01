package ui;

import java.util.Scanner;

public class MainMenu {

    public static void showMenu() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Client Management");
            System.out.println("2. Employee Management");
            System.out.println("3. Transaction Management");
            System.out.println("4. Reports");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    ClientUi.showClientMenu();
                    break;
                case 2:
                    EmployeeUi.showEmployeeMenu();
                    break;
                case 3:
                    // You can later create TransactionUi.showTransactionMenu();
                    System.out.println("Transaction menu coming soon!");
                    break;
                case 4:
                    // You can later create ReportService.showReports();
                    System.out.println("Report feature coming soon!");
                    break;
                case 5:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
