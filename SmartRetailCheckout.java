import java.util.Scanner;

public class SmartRetailCheckout {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Smart Retail Checkout ===");

        // TODO 1: Prompt for category (G/E/C/H) and read as char
        System.out.print("Enter product category (G/E/C/H): ");
        char category = input.next().charAt(0);

        // TODO 2: Prompt for quantity (int). Validate: > 0
        System.out.print("Enter quantity: ");
        int qty = input.nextInt();
        while (qty <= 0) {
            System.out.println("Quantity must be greater than 0. Please try again.");
            qty = input.nextInt();
        }

        // TODO 3: Prompt for unit price (double). Validate: > 0
        System.out.print("Enter unit price: ");
        double price = input.nextDouble();
        while (price <= 0) {
            System.out.println("Unit price must be greater than 0. Please try again.");
            price = input.nextDouble();
        }

        // TODO 4: Prompt for member status (Y/N) -> boolean isMember
        System.out.print("Is the customer a member? (Y/N): ");
        boolean isMember = input.next().charAt(0) == 'Y';

        // TODO 5: Prompt for clearance (Y/N) -> boolean isClearance
        System.out.print("Is the product clearance? (Y/N): ");
        boolean isClearance = input.next().charAt(0) == 'Y';

        // TODO 6: Prompt coupon code (String), allow empty
        System.out.print("Enter coupon code (empty for no coupon): ");
        input.nextLine();
        String coupon = input.nextLine();

        double subtotal = qty * price;

        // TODO 7: Base discount tiers (nested if/else ladder)
        double baseDiscountRate = 0.0;
        if (qty >= 20) baseDiscountRate = 0.12;
        else if (qty >= 10) baseDiscountRate = 0.07;
        else if (qty >= 5) baseDiscountRate = 0.03;

        // TODO 8: Member bonus: if isMember AND subtotal >= 200 -> add 0.05
        double discountRate = baseDiscountRate;
        if (isMember && subtotal >= 200) discountRate += 0.05;

        // TODO 9: Apply discount (multiple statements in if)
        double discountedSubtotal = subtotal * (1 - discountRate);

        // TODO 10: Coupon rule using AND + NOT:
        // if coupon == "SAVE10" AND NOT clearance -> subtract 10 (min 0)
        // discountedSubtotal = Math.max(0, discountedSubtotal - 10);
        if (coupon.equals("SAVE10") && !isClearance) {
            discountedSubtotal = Math.max(0, discountedSubtotal - 10);
        }

        // TODO 11: Tax rate using switch(category)
        double taxRate = switch (category) {
            case 'G' -> 0.0;
            case 'E' -> 0.08;
            case 'C' -> 0.06;
            case 'H' -> 0.05;
            default -> 0.07;
        };

        double tax = discountedSubtotal * taxRate;
        double finalTotal = discountedSubtotal + tax;

        // TODO 12: Risk flag with precedence:
        // (subtotal > 1000 AND NOT member) OR qty > 50 OR (price > 500 AND category == 'E')
        boolean highRisk = false;
        if (subtotal > 1000 && !isMember) highRisk = true;
        else if (qty > 50) highRisk = true;
        else if (price > 500 && category == 'E') highRisk = true;

        // TODO 13: Conditional operator for risk label
        String riskLabel = highRisk ? "HIGH_RISK" : "NORMAL";

        System.out.println("\n--- Receipt ---");
        System.out.printf("Category: %c%n", category);
        System.out.printf("Qty: %d%n", qty);
        System.out.printf("Unit Price: $%.2f%n", price);
        System.out.printf("Subtotal: $%.2f%n", subtotal);
        System.out.printf("Discount Rate: %.0f%%%n", discountRate * 100);
        System.out.printf("After Discounts: $%.2f%n", discountedSubtotal);
        System.out.printf("Tax Rate: %.0f%%%n", taxRate * 100);
        System.out.printf("Tax: $%.2f%n", tax);
        System.out.printf("Final Total: $%.2f%n", finalTotal);
        System.out.println("Risk Flag: " + riskLabel);

        input.close();
    }
}
