package managersbill;

import java.util.Scanner;

public class Restaurant {
    private Menu menu = new Menu();
    private Order currentOrder = new Order();
    private Bill bill = new Bill();
    private Scanner scanner = new Scanner(System.in);
    
             ////////////////////BigBrainTime/////////////////////////////////
             //////////////////////////////////////////////////////////////////
    
    public void startSystem() {
        System.out.println("===== Digital Wizards Cafe =====");
        System.out.println("Managers: Cynthia  / Masrur ");
        
        while (true) {
            displayMainMenu();
            int choice = getChoice(1, 4);
            
            switch (choice) {
                case 1:
                    displayMenu();
                    break;
                case 2:
                    placeOrder();
                    break;
                case 3:
                    authenticateManager();
                    break;
                case 4:
                    exitSystem();
                    return;
            }
        }
    }
                               ///////1///////
                              ///////////////    
                              
    private void authenticateManager() {
        System.out.print("\nEnter manager password: ");
        String password = scanner.nextLine();
        
        if (password.equals("mas") || password.equals("cyn")) {
            bill.printBill(currentOrder);
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        } else {
            System.out.println("Access denied! Only managers can generate bills.");
        }
    }

    private void displayMainMenu() {
        System.out.println("\n===== MAIN MENU =====");
        System.out.println("1. Display Menu");
        System.out.println("2. Place Order");
        System.out.println("3. Generate Bill (Manager Only)");
        System.out.println("4. Exit");
        System.out.print("Enter your choice (1-4): ");
    }

    private void displayMenu() {
        menu.display();
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }

    private void placeOrder() {
        menu.display();
        System.out.print("\nEnter item number (0 to finish): ");
        
        while (true) {
            int itemChoice = getChoice(0, menu.getMenuSize());
            if (itemChoice == 0) break;
            
            String item = menu.getItem(itemChoice - 1);
            double price = menu.getPrice(itemChoice - 1);
            currentOrder.addItem(item, price);
            
            System.out.print("Add another item (0 to finish): ");
        }
    }

    private int getChoice(int min, int max) {
        while (true) {
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice >= min && choice <= max) return choice;
                System.out.printf("Enter number between %d-%d: ", min, max);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter number: ");
            }
        }
    }

    private void exitSystem() {
        System.out.println("\n JAA BHAAG!");
        scanner.close();
    }
}