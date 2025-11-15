import exception.DuplicateEntryException;
import exception.ResourceNotFoundException;
import service.CustomerManager;
import service.MenuManager;
import service.OrderManager;
import ui.CustomerUI;
import ui.MenuItemUI;
import ui.OrderUI;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws DuplicateEntryException, ResourceNotFoundException {
        Scanner sc = new Scanner(System.in);
        MenuManager menuManager = new MenuManager();
        CustomerManager customerManager = new CustomerManager();
        OrderManager orderManager = new OrderManager();

        int choice;
        do {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Menu Item Management");
            System.out.println("2. Customer Management");
            System.out.println("3. Order Management");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> MenuItemUI.showMenu(sc, menuManager);
                case 2 -> CustomerUI.showMenu(sc, customerManager);
                case 3 -> OrderUI.showMenu(sc, orderManager);
                case 4 -> System.out.println("Thank you!");
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }

}