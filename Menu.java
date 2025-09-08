package managersbill;

import java.util.ArrayList;

public class Menu {
    private ArrayList<String> items = new ArrayList<>();
    private ArrayList<Double> prices = new ArrayList<>();

    public Menu() {
        //  15 fast food items 
        addItem("Beef Burger", 350.0);
        addItem("Chicken Burger", 250.0);
        addItem("Cheese Pizza", 550.0);
        addItem("Chicken Wings (6pcs)", 320.0);
        addItem("French Fries", 120.0);
        addItem("Chicken Nuggets (8pcs)", 180.0);
        addItem("Grilled Sandwich", 220.0);
        addItem("Pasta (Regular)", 200.0);
        addItem("Fried Chicken (2pcs)", 280.0);
        addItem("Ice Cream Sundae", 150.0);
        addItem("Soft Drink (500ml)", 60.0);
        addItem("Mineral Water", 40.0);
        addItem("Chocolate Shake", 180.0);
        addItem("Garlic Bread", 90.0);
        addItem("Salad Bowl", 160.0);
    }

    public void addItem(String item, double price) {
        items.add(item);
        prices.add(price);
    }

    public void display() {
        System.out.println("\n===== MENU =====");
        for (int i = 0; i < items.size(); i++) {
            System.out.printf("%2d. %-25s ৳%.2f%n", (i+1), items.get(i), prices.get(i));
        }
    }

    public String getItem(int index) {
        if (index >= 0 && index < items.size()) {
            return items.get(index);
        }
        return null;
    }

    public double getPrice(int index) {
        if (index >= 0 && index < prices.size()) {
            return prices.get(index);
        }
        return 0.0;
    }

    public int getMenuSize() {
        return items.size();
    }
}