package ui;



import java.util.*;
import dao.ClientDao;
import model.Client;

public class ClientUi {
    private static final Scanner sc = new Scanner(System.in);
    
	private static final ClientDao clientDAO = new ClientDao();

    public static void showClientMenu() {
        while (true) {
            System.out.println("\n===== CLIENT MENU =====");
            System.out.println("1. Add Client");
            System.out.println("2. View All Clients");
            System.out.println("3. Delete Client");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addClient();
                    break;
                case 2:
                    viewClients();
                    break;
                case 3:
                    deleteClient();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void addClient() {
        try {
            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter mobile: ");
            String mobile = sc.nextLine();

            System.out.print("Enter work type: ");
            String workType = sc.nextLine();

            System.out.print("Enter total amount: ");
            double totalAmount = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter status (Active/Inactive): ");
            String status = sc.nextLine();

            Client c = new Client(0, name, mobile, workType, totalAmount, status);
            clientDAO.addClient(c);

            System.out.println("✅ Client added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void viewClients() {
        try {
            List<Client> list = clientDAO.getAllClients();
            if (list.isEmpty()) {
                System.out.println("No clients found!");
                return;
            }
            System.out.println("\n--- Client List ---");
            for (Client c : list) {
                System.out.println(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void deleteClient() {
        try {
            System.out.print("Enter client ID to delete: ");
            int id = sc.nextInt();
            sc.nextLine();
            clientDAO.deleteClient(id);
            System.out.println("🗑️ Client deleted successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
