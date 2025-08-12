import java.util.Scanner;
public class GroceryStore {
    private static Scanner scanner = new Scanner(System.in);

    private static int[] inventory = {
        50, 30, 25, 20, 40,
        15, 10, 60, 45, 35,
        25, 30, 50, 20, 25
    };

    private static String[] items = {
        "Apples", "Banana", "Bread", "Milk", "Eggs",
        "Cheese", "Chicken", "Rice", "Pasta", "Tomatoes",
        "Onions", "Carrots", "Potatoes", "Orange Juice", "Yogurt"
    };

    private static float[] unitPrices = {
        2.50f, 1.20f, 3.00f, 4.50f, 2.80f,
        5.75f, 8.99f, 3.25f, 3.75f, 1.95f,
        1.50f, 2.10f, 3.60f, 4.25f, 3.50f
    };

    private static boolean checkInventory(int itemIndex, int requestedQuantity) {
        if (inventory[itemIndex] >= requestedQuantity) {
            return true;
        } else {
            System.out.printf("Sorry! Only %d units of %s available.\n", inventory[itemIndex], items[itemIndex]);
            return false;
        }
    }

    private static void updateInventory(int itemIndex, int soldQuantity) {
        inventory[itemIndex] -= soldQuantity;
        System.out.printf("Inventory updated: %s remaining stock: %d\n", 
                         items[itemIndex], inventory[itemIndex]);
    }
    
    private static void displayInventoryStatus() {
        System.out.println("\n=== CURRENT INVENTORY ===");
        for (int i = 0; i < items.length; i++) {
            String status = inventory[i] < 5 ? " [LOW STOCK]" : "";
            System.out.printf("%s: %d units%s\n", items[i], inventory[i], status);
        }
    }

    public static void main(String[] args) {
        System.out.println("Welcome to Java Grocery Store Management System!");
    
        while (true) {
            System.out.println("\n" + "=".repeat(40));
            System.out.println("         MAIN MENU");
            System.out.println("=".repeat(40));
            System.out.println("1. Start Shopping");
            System.out.println("2. View Available Items");
            System.out.println("3. Check Average Price");
            System.out.println("4. Filter Items by Price");
            System.out.println("5. View Inventory Status");
            System.out.println("6. Exit");
            System.out.print("Choose option (1-6): ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    startShopping();
                    break;
                case "2":
                    displayAvailableItems();
                    break;
                case "3":
                    displayAveragePrice();
                    break;
                case "4":
                    filterItemsBelowPrice();
                    break;
                case "5":
                    displayInventoryStatus();
                    break;
                case "6":
                case "Exit":
                case "exit":
                    System.out.println("Thank you for using Grocery Store System!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please select 1-6.");
            }
        }
    }
    
    private static void startShopping() {
        float totalBill = 0.0f;

        System.out.println("\n=== SHOPPING CART ===");
        displayAvailableItems();

        while (true) {
            System.out.println("\nEnter item name (or 'Complete' to finish shopping): ");
            String itemName = scanner.nextLine().trim();

            if (itemName.equalsIgnoreCase("Complete")) {
                break;
            }

            totalBill += processItemPurchase(itemName);
        }

        printTotalBill(totalBill);
    }

    private static int findItemIndex(String itemName) {
        for (int i = 0; i < items.length;i++) {
            if (items[i].equalsIgnoreCase(itemName)) {
                return i;
            }
        }

        return -1;
    }

    private static void displayAvailableItems() {
        System.out.println("Available Items:");
        for (int i = 0; i < items.length; i++) {
            System.out.printf("%d, %s - $%.2f\n", i + 1, items[i], unitPrices[i]);
        }
    }
    
    private static float processItemPurchase(String itemName) {
        int itemIndex = findItemIndex(itemName);

        if (itemIndex == -1) {
            System.out.println("Sorry, item '" + itemName + "' not available.");
            return 0.0f;
        }

        float unitPrice = unitPrices[itemIndex];
        System.out.printf("Found: %s - $%.2f per unit (Stock: %d)\n", items[itemIndex], unitPrice, inventory[itemIndex]);

        if (inventory[itemIndex] == 0) {
            System.out.println("Sorry, this item is out of stock!");
            return 0.0f;
        }

        int quantity = getQuantityInput();

        if (!checkInventory(itemIndex, quantity)) {
            return 0.0f;
        }

        updateInventory(itemIndex, quantity);

        float itemTotal = unitPrice * quantity;
        System.out.printf("Added: %d x %s = $%.2f\n", quantity, items[itemIndex], itemTotal);

        return itemTotal;
    }

    private static int getQuantityInput() {
        while (true) {
            try {
                System.out.print("Enter quantity: ");
                String input = scanner.nextLine().trim();
                int quantity = Integer.parseInt(input);

                if (quantity <= 0) {
                    System.out.println("Pleae enter a positive number.");
                    continue;
                }
                return quantity;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
                System.out.println("Error details: "+ e.getMessage());
            }
        }
    }

    private static void printTotalBill(float totalBill) {
        System.out.println("\n" + "=".repeat(30));
        System.out.println("         FINAL BILL");
        System.out.println("=".repeat(30));
        System.out.printf("Total Amount: $%.2f\n", totalBill);
        System.out.println("=".repeat(30));
    }

    private static float calculateAveragePrices() {
        float sum = 0.0f;

        for (float price : unitPrices) {
            sum += price;
        }

        return sum / unitPrices.length;
    }

    private static void displayAveragePrice() {
        float average = calculateAveragePrices();
        System.out.printf("Average item price: $%.2f\n", average);
    }

    private static void filterItemsBelowPrice() {
        System.out.print("Enter maximum price to filter: $");

        try {
            String input = scanner.nextLine().trim();
            float maxPrice = Float.parseFloat(input);

            System.out.printf("\nItems below $%.2f:\n", maxPrice);
            System.out.println("-".repeat(30));

            boolean found = false;
            for (int i = 0; i < items.length; i++) {
                if (unitPrices[i] < maxPrice) {
                    System.out.printf("%s - $%.2f\n", items[i], unitPrices[i]);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No items found below $" + maxPrice);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid price format!! Please enter a valid number.");
        }
    }

    private static float applyDiscounts(float totalBill) {
        float discountedBill = totalBill;
        String discountReason = "";

        if (totalBill >= 100.0f) {
            discountedBill = totalBill * 0.90f;
            discountReason = "10% discount for purchases over $100";
        } else if (totalBill >= 50.0f) {
            discountedBill = totalBill * 0.95f;
        }

        if (discountedBill < totalBill) {
            System.out.println("\nDiscount Applied: " + discountReason);
            System.out.printf("Original Bill: $%.2f\n", totalBill);
            System.out.printf("Discount: -$%.2f\n", totalBill - discountedBill);
            System.out.printf("Final Bill: $%.2f\n", discountedBill);
        }

        return discountedBill;
    }

    private static float getFloatInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();

                if (input.isEmpty()) {
                    System.out.println("Input cannot be empty!");
                    continue;
                }

                return Float.parseFloat(input);
            } catch (NumberFormatException e) {
                System.out.println("NumberFormatException: Invalid number format!");
                System.out.println("Please enter a valid decimal number.");
                System.out.println("Examples: 12.50, 5, 0.75");
            }
        }
    }

    private static String getItemAtIndex(int index) {
        try {
            return items[index];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException caught!");
            System.out.println("Invalid index: " + index);
            System.out.println("Valid range: 0 to " + (items.length - 1));
            return null;
        }
    }
}