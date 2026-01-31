import java.util.Scanner;

public class ZerLearning {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Variables
        String item;
        double price;
        int quantity;
        double total;
        boolean hasPaid;
        boolean hasDonated;
        int donationAmount = 1;

        // --- User Input ---
        System.out.print("What item do you want to buy? ");
        item = scanner.nextLine();

        System.out.print("What is the price of the product? $");
        price = scanner.nextDouble();

        System.out.print("How many do you want to buy? ");
        quantity = scanner.nextInt();

        System.out.print("Would you like to donate $1 to charity? (true/false) ");
        hasDonated = scanner.nextBoolean();

        System.out.print("Have you paid for your order? (true/false) ");
        hasPaid = scanner.nextBoolean();

        ß
        total = price * quantity;

        if (hasDonated) {
            total += donationAmount;
        }

       ß
        System.out.println("\n===== RECEIPT =====");
        System.out.println("Item: " + item);
        System.out.println("Quantity: " + quantity);
        System.out.printf("Price per item: $%.2f%n", price);
        if (hasDonated) {
            System.out.println("Donation added: $" + donationAmount);
        }
        System.out.printf("Total: $%.2f%n", total);
        System.out.println("===================");

       ß
        if (hasPaid) {
            System.out.println("Payment Status: Paid");
            System.out.println("Thank you for your order! Have a nice day.");
        } else {
            System.out.println("Payment Status: Pending");
            System.out.println("Please be prepared to pay for your order soon!");
        }

        if (hasDonated) {
            System.out.println("Thank you for your donation!");
        } else {
            System.out.println("No worries, maybe next time!");
        }

        scanner.close();
    }
}
