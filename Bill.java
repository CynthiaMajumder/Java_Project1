package managersbill;

import java.util.Scanner;

public class Bill {
    private Scanner scanner = new Scanner(System.in);

    public void printBill(Order order) {
        if (order.isEmpty()) {
            System.out.println("\nNo items to generate bill!");
            return;
        }
        
        order.displayOrder();
        double total = order.calculateTotal();
        
                             ///2///
                            ///////
                            
        System.out.print("\nApply discount? (Enter percentage or 0 for none): ");
        double discountPercent = getValidPercentage();
        
        if (discountPercent > 0) {
            double discountAmount = total * (discountPercent / 100);
            total -= discountAmount;
            System.out.printf("Discount (%.0f%%): -৳%.2f%n", discountPercent, discountAmount);
            System.out.printf("NEW TOTAL: ৳%.2f%n", total);
        }
        
        // Process payment
        System.out.print("\nEnter amount paid by customer: ৳");
        double amountPaid = getValidPayment(total);
        double change = amountPaid - total;
        
        
                     /// receipt 3///
                     ///////////////
        
        System.out.println("\n===== RECEIPT =====");
        order.displayOrder();
        if (discountPercent > 0) {
            System.out.printf("Discount Applied: %.0f%%%n", discountPercent);
        }
        System.out.printf("TOTAL PAYABLE: ৳%.2f%n", total);
        System.out.printf("AMOUNT PAID: ৳%.2f%n", amountPaid);
        System.out.printf("CHANGE: ৳%.2f%n", change);
        System.out.println("Thank you for dining with us!");
    }

    private double getValidPercentage() {
        while (true) {
            try {
                double percent = Double.parseDouble(scanner.nextLine());
                if (percent >= 0 && percent <= 100) return percent;
                System.out.print("Enter 0-100: ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter percentage: ");
            }
        }
    }

    private double getValidPayment(double minimum) {
        while (true) {
            try {
                double payment = Double.parseDouble(scanner.nextLine());
                if (payment >= minimum) return payment;
                System.out.printf("Amount must be at least ৳%.2f: ", minimum);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter amount: ");
            }
        }
    }
}
