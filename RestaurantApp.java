package managersbill;

import javax.swing.*;
import java.util.ArrayList;

public class RestaurantApp {
    public static void main(String[] args) {
        RestaurantManager manager = new RestaurantManager();
        manager.startSystem();
    }
}

class RestaurantMenu {
    private ArrayList<String> items = new ArrayList<>();
    private ArrayList<Double> prices = new ArrayList<>();

    public RestaurantMenu() {
        initializeMenu();
    }

    private void initializeMenu() {
        addMenuItem("Beef Burger", 350.0);
        addMenuItem("Chicken Burger", 250.0);
        addMenuItem("Cheese Pizza", 550.0);
        addMenuItem("Chicken Wings (6pcs)", 320.0);
        addMenuItem("French Fries", 120.0);
        addMenuItem("Chicken Nuggets (8pcs)", 180.0);
        addMenuItem("Grilled Sandwich", 220.0);
        addMenuItem("Pasta (Regular)", 200.0);
        addMenuItem("Fried Chicken (2pcs)", 280.0);
        addMenuItem("Ice Cream Sundae", 150.0);
        addMenuItem("Soft Drink (500ml)", 60.0);
        addMenuItem("Mineral Water", 40.0);
        addMenuItem("Chocolate Shake", 180.0);
        addMenuItem("Garlic Bread", 90.0);
        addMenuItem("Salad Bowl", 160.0);
    }

    public void addMenuItem(String item, double price) {
        items.add(item);
        prices.add(price);
    }

    public String displayMenu() {
        StringBuilder menuText = new StringBuilder("===== MENU =====\n");
        for (int i = 0; i < items.size(); i++) {
            menuText.append(String.format("%2d. %-20s ৳%.2f%n", 
                (i+1), items.get(i), prices.get(i)));
        }
        return menuText.toString();
    }

    public String getMenuItem(int index) {
        if (index >= 0 && index < items.size()) {
            return items.get(index);
        }
        return null;
    }

    public double getItemPrice(int index) {
        if (index >= 0 && index < prices.size()) {
            return prices.get(index);
        }
        return 0.0;
    }

    public int getMenuSize() {
        return items.size();
    }
}

class CustomerOrder {
    private ArrayList<String> orderedItems = new ArrayList<>();
    private ArrayList<Double> orderedPrices = new ArrayList<>();
    private ArrayList<Integer> quantities = new ArrayList<>();

    public void addOrderItem(String item, double price, int quantity) {
        if (item != null && price > 0 && quantity > 0) {
            orderedItems.add(item);
            orderedPrices.add(price);
            quantities.add(quantity);
        }
    }

    public String displayCurrentOrder() {
        if (orderedItems.isEmpty()) {
            return "No items ordered yet!";
        }
        
        StringBuilder orderText = new StringBuilder("===== YOUR ORDER =====\n");
        for (int i = 0; i < orderedItems.size(); i++) {
            double itemTotal = orderedPrices.get(i) * quantities.get(i);
            orderText.append(String.format("%2d. %-15s %2d x ৳%.2f = ৳%.2f%n",
                (i+1), orderedItems.get(i), quantities.get(i), 
                orderedPrices.get(i), itemTotal));
        }
        orderText.append("-----------------------------\n");
        orderText.append(String.format("TOTAL: ৳%.2f%n", calculateOrderTotal()));
        return orderText.toString();
    }

    public double calculateOrderTotal() {
        double total = 0;
        for (int i = 0; i < orderedItems.size(); i++) {
            total += orderedPrices.get(i) * quantities.get(i);
        }
        return total;
    }

    public boolean isOrderEmpty() {
        return orderedItems.isEmpty();
    }

    public void clearOrder() {
        orderedItems.clear();
        orderedPrices.clear();
        quantities.clear();
    }
}

class BillingSystem {
    public void processBill(CustomerOrder order) {
        if (order.isOrderEmpty()) {
            showMessage("No items to generate bill!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        double total = order.calculateOrderTotal();
        
        // Apply discount
        Double discountPercent = getValidDoubleInput(
            order.displayCurrentOrder() + "\nEnter discount percentage (0 for none):", 
            "Discount Application", 
            0.0, 100.0);
        
        if (discountPercent == null) return;
        
        if (discountPercent > 0) {
            double discountAmount = total * (discountPercent / 100);
            total -= discountAmount;
            showMessage(String.format("Applied %.0f%% discount: -৳%.2f%nNew Total: ৳%.2f", 
                discountPercent, discountAmount, total), "Discount Applied", JOptionPane.INFORMATION_MESSAGE);
        }
        
     // Process payment
        while (true) {
            Double amountPaid = getValidDoubleInput(
                "Total Amount: ৳" + total + "\nEnter amount paid by customer:", 
                "Payment Processing", 
                0.0, Double.MAX_VALUE);
            
            if (amountPaid == null) return;
            
            if (amountPaid < total) {
                double shortage = total - amountPaid;
                showMessage(String.format("Insufficient payment!%nYou need to add ৳%.2f more.", shortage), 
                          "Payment Required", JOptionPane.WARNING_MESSAGE);
                continue;
            }
            
            double change = amountPaid - total;
            generateReceipt(order, discountPercent, total, amountPaid, change);
            break;
        }
    }


    private void generateReceipt(CustomerOrder order, double discount, double total, 
                               double paid, double change) {
        StringBuilder receipt = new StringBuilder("===== RECEIPT =====\n");
        receipt.append(order.displayCurrentOrder());
        
        if (discount > 0) {
            receipt.append(String.format("Discount Applied: %.0f%%%n", discount));
        }
        
        receipt.append(String.format("TOTAL PAYABLE: ৳%.2f%n", total));
        receipt.append(String.format("AMOUNT PAID: ৳%.2f%n", paid));
        receipt.append(String.format("CHANGE: ৳%.2f%n", change));
        receipt.append("Thank you for dining with us!");
        
        showMessage(receipt.toString(), "Digital Wizards Receipt", JOptionPane.INFORMATION_MESSAGE);
        order.clearOrder();
    }

    private Double getValidDoubleInput(String message, String title, double min, double max) {
        while (true) {
            try {
                String input = JOptionPane.showInputDialog(null, message, title, JOptionPane.QUESTION_MESSAGE);
                if (input == null) return null; // User cancelled
                
                double value = Double.parseDouble(input);
                if (value >= min && value <= max) {
                    return value;
                }
                showMessage(String.format("Please enter value between %.2f and %.2f", min, max), 
                          "Invalid Input", JOptionPane.WARNING_MESSAGE);
            } catch (NumberFormatException e) {
                showMessage("Please enter a valid number", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(null, message, title, messageType);
    }
}

class RestaurantManager {
    private RestaurantMenu menu = new RestaurantMenu();
    private CustomerOrder currentOrder = new CustomerOrder();
    private BillingSystem billingSystem = new BillingSystem();
    private ImageIcon appIcon = createAppIcon();

    public void startSystem() {
        while (true) {
            String[] options = {"Display Menu", "Place Order", "Generate Bill", "Exit"};
            int choice = showOptionDialog(
                "===== Digital Wizards Cafe =====" +
                "\nManagers: Masrur  / Cynthia ", 
                "Restaurant Management", 
                options);
            
            switch (choice) {
                case 0:
                    displayMenu();
                    break;
                case 1:
                    takeOrder();
                    break;
                case 2:
                    authenticateManager();
                    break;
                case 3:
                    exitSystem();
                    return;
                default:
                    // Do nothing
            }
        }
    }

    private ImageIcon createAppIcon() {
        // Implement your icon creation or loading here
        return null; // Return null if no icon available
    }

    private int showOptionDialog(String message, String title, String[] options) {
        return JOptionPane.showOptionDialog(null, 
            message, 
            title, 
            JOptionPane.DEFAULT_OPTION, 
            JOptionPane.PLAIN_MESSAGE, 
            appIcon, 
            options, 
            options[0]);
    }

    private void authenticateManager() {
        String password = JOptionPane.showInputDialog(null, 
            "Enter manager password:", 
            "Manager Authentication", 
            JOptionPane.QUESTION_MESSAGE);
        
        if (password != null && (password.equals("mas") || password.equals("cyn"))) {
            billingSystem.processBill(currentOrder);
        } else {
            showMessage("Access denied! Only managers can generate bills.", 
                       "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void displayMenu() {
        showMessage(menu.displayMenu(), "Restaurant Menu", JOptionPane.INFORMATION_MESSAGE);
    }

    private void takeOrder() {
        while (true) {
            String menuText = menu.displayMenu();
            Integer itemChoice = getValidIntegerInput(
                menuText + "\nEnter item number (0 to finish):", 
                "Place Order", 
                0, menu.getMenuSize());
            
            if (itemChoice == null || itemChoice == 0) break;
            
            String item = menu.getMenuItem(itemChoice - 1);
            double price = menu.getItemPrice(itemChoice - 1);
            
            Integer quantity = getValidIntegerInput(
                "Selected: " + item + " (৳" + price + ")\nEnter quantity:", 
                "Quantity", 
                1, 100);
            
            if (quantity == null) continue;
            
            currentOrder.addOrderItem(item, price, quantity);
            showMessage("Added " + quantity + " x " + item, "Item Added", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private Integer getValidIntegerInput(String message, String title, int min, int max) {
        while (true) {
            try {
                String input = JOptionPane.showInputDialog(null, message, title, JOptionPane.QUESTION_MESSAGE);
                if (input == null) return null; // User cancelled
                
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                showMessage(String.format("Please enter value between %d and %d", min, max), 
                          "Invalid Input", JOptionPane.WARNING_MESSAGE);
            } catch (NumberFormatException e) {
                showMessage("Please enter a valid whole number", "Invalid Input", JOptionPane.WARNING_MESSAGE);
            }
        }
    }

    private void exitSystem() {
        showMessage("Thank you for using Digital Wizards Billing System", 
                   "Goodbye", JOptionPane.INFORMATION_MESSAGE);
        System.exit(0);
    }

    private void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(null, message, title, messageType);
    }
}
