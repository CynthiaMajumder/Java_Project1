package managersbill;

import java.util.ArrayList;
import java.util.Scanner;

public class Order {
    private ArrayList<String> orderedItems = new ArrayList<>();
    private ArrayList<Double> orderedPrices = new ArrayList<>();
    private ArrayList<Integer> quantities = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void addItem(String item, double price) {
        System.out.print("Enter quantity for " + item + ": ");
        int quantity = getPositiveInteger();
        
        orderedItems.add(item);
        orderedPrices.add(price);
        quantities.add(quantity);
        System.out.printf("Added %d x %s (৳%.2f each)%n", quantity, item, price);
    }

    public void displayOrder() {
        if (orderedItems.isEmpty()) {
            System.out.println("\nNo items ordered yet!");
            return;
        }
        
        System.out.println("\n===== YOUR ORDER =====");
        double total = 0;
        for (int i = 0; i < orderedItems.size(); i++) {
            double itemTotal = orderedPrices.get(i) * quantities.get(i);
            System.out.printf("%2d. %-25s %2d x ৳%.2f = ৳%.2f%n",
                (i+1), orderedItems.get(i), quantities.get(i), 
                orderedPrices.get(i), itemTotal);
            total += itemTotal;
        }
        System.out.println("-----------------------------");
        System.out.printf("TOTAL: ৳%.2f%n", total);
    }

    public double calculateTotal() {
        double total = 0;
        for (int i = 0; i < orderedItems.size(); i++) {
            total += orderedPrices.get(i) * quantities.get(i);
        }
        return total;
    }

    public boolean isEmpty() {
        return orderedItems.isEmpty();
    }

    private int getPositiveInteger() {
        while (true) {
            try {
                int input = Integer.parseInt(scanner.nextLine());
                if (input > 0) return input;
                System.out.print("Please enter positive number: ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a number: ");
            }
        }
    }
}
