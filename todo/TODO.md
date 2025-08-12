# Java Grocery Store Project - Complete Tutorial

## Overview
This tutorial covers building a complete grocery store management system in Java, implementing all 14 tasks with detailed explanations of each syntax and common exceptions.

---

## Task 1: String Array of Items

### Code Implementation
```java
public class GroceryStore {
    // Task 1: Create String array of grocery items (10-25 items)
    private static String[] items = {
        "Apples", "Bananas", "Bread", "Milk", "Eggs", 
        "Cheese", "Chicken", "Rice", "Pasta", "Tomatoes",
        "Onions", "Carrots", "Potatoes", "Orange Juice", "Yogurt"
    };
}
```

### Syntax Explanation
- `String[]` - Declares a String array type
- `items` - Array variable name
- `{}` - Array initialization with literal values
- `private static` - Access modifier and storage class
- Each string is enclosed in double quotes and separated by commas

---

## Task 2: Float Array of Unit Prices

### Code Implementation
```java
// Task 2: Create float array of unit prices corresponding to items
private static float[] unitPrices = {
    2.50f, 1.20f, 3.00f, 4.50f, 2.80f,
    5.75f, 8.99f, 3.25f, 2.75f, 1.95f,
    1.50f, 2.10f, 3.80f, 4.25f, 3.50f
};
```

### Syntax Explanation
- `float[]` - Declares a float array type
- `f` suffix - Indicates float literal (without it, Java treats decimals as double)
- Array length must match the items array length
- Index correspondence: `items[0]` price is `unitPrices[0]`

---

## Task 3: Import and Create Scanner Object

### Code Implementation
```java
import java.util.Scanner;

public class GroceryStore {
    // Task 3: Create Scanner object for console input
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        // Scanner is ready to use
    }
}
```

### Syntax Explanation
- `import java.util.Scanner;` - Imports Scanner class from java.util package
- `Scanner scanner` - Declares Scanner variable
- `new Scanner(System.in)` - Creates Scanner object to read from standard input
- `System.in` - Standard input stream (keyboard)

---

## Task 4: Create Infinite Loop

### Code Implementation
```java
public static void main(String[] args) {
    // Task 4: Main infinite loop - runs until user types "Exit"
    while (true) {
        System.out.println("\n=== GROCERY STORE SYSTEM ===");
        System.out.println("Type 'Exit' to quit the program");
        System.out.print("Press Enter to start shopping or type Exit: ");
        
        String userChoice = scanner.nextLine().trim();
        
        // Check if user wants to exit (case-insensitive)
        if (userChoice.equalsIgnoreCase("Exit")) {
            System.out.println("Thank you for using Grocery Store System!");
            break;
        }
        
        // Call shopping method
        startShopping();
    }
    
    scanner.close(); // Close scanner when done
}
```

### Syntax Explanation
- `while (true)` - Creates infinite loop (condition always true)
- `scanner.nextLine()` - Reads entire line of input including spaces
- `.trim()` - Removes leading/trailing whitespace
- `equalsIgnoreCase()` - Compares strings ignoring case sensitivity
- `break` - Exits the loop
- `scanner.close()` - Releases system resources

---

## Task 5: Inner Infinite Loop for Purchases

### Code Implementation
```java
private static void startShopping() {
    float totalBill = 0.0f;
    
    System.out.println("\n=== SHOPPING CART ===");
    displayAvailableItems();
    
    // Task 5: Inner infinite loop for adding items
    while (true) {
        System.out.print("\nEnter item name (or 'Complete' to finish shopping): ");
        String itemName = scanner.nextLine().trim();
        
        // Check if user wants to complete shopping (case-insensitive)
        if (itemName.equalsIgnoreCase("Complete")) {
            break;
        }
        
        // Process the item purchase
        totalBill += processItemPurchase(itemName);
    }
    
    // Task 9: Print total bill
    printTotalBill(totalBill);
}
```

### Syntax Explanation
- Nested `while (true)` - Inner infinite loop inside outer loop
- `float totalBill = 0.0f` - Initialize total with float literal
- `+=` - Compound assignment operator (adds and assigns)
- Method calls organize code into logical sections

---

## Task 6: Get User Input and Check Array

### Code Implementation
```java
private static int findItemIndex(String itemName) {
    // Task 6 & 10: Search for item in array and return index
    for (int i = 0; i < items.length; i++) {
        if (items[i].equalsIgnoreCase(itemName)) {
            return i; // Return index if found
        }
    }
    return -1; // Return -1 if not found
}

private static void displayAvailableItems() {
    System.out.println("Available Items:");
    for (int i = 0; i < items.length; i++) {
        System.out.printf("%d. %s - $%.2f\n", i + 1, items[i], unitPrices[i]);
    }
}
```

### Syntax Explanation
- `for (int i = 0; i < items.length; i++)` - Standard for loop
- `items.length` - Array property containing number of elements
- `return i` - Returns the index position when item found
- `return -1` - Convention for "not found" in search operations
- `System.out.printf()` - Formatted output similar to C's printf
- `%.2f` - Format specifier for 2 decimal places

---

## Task 7 & 8: Get Price and Calculate Total

### Code Implementation
```java
private static float processItemPurchase(String itemName) {
    // Task 6: Find item index
    int itemIndex = findItemIndex(itemName);
    
    if (itemIndex == -1) {
        System.out.println("Sorry, item '" + itemName + "' not available.");
        return 0.0f;
    }
    
    // Task 7: Get item price from same index position
    float unitPrice = unitPrices[itemIndex];
    System.out.printf("Found: %s - $%.2f per unit\n", items[itemIndex], unitPrice);
    
    // Task 8: Get quantity and calculate item total
    int quantity = getQuantityInput();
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
                System.out.println("Please enter a positive number.");
                continue;
            }
            return quantity;
            
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a valid number.");
            System.out.println("Error details: " + e.getMessage());
        }
    }
}
```

### Syntax Explanation
- `itemIndex == -1` - Checks if item was not found
- `unitPrices[itemIndex]` - Array access using computed index
- `Integer.parseInt()` - Converts string to integer
- `try-catch` block - Exception handling mechanism
- `NumberFormatException` - Thrown when string cannot be parsed as number
- `continue` - Skips rest of loop iteration and starts next iteration

---

## NumberFormatException Detailed Explanation

### What is NumberFormatException?
NumberFormatException is a runtime exception that occurs when attempting to convert a string to a numeric type, but the string doesn't contain a valid number.

### Common Scenarios:
```java
// These will throw NumberFormatException:
Integer.parseInt("hello");     // Non-numeric string
Integer.parseInt("12.5");      // Decimal in integer parsing
Integer.parseInt("");          // Empty string
Integer.parseInt("  ");        // Whitespace only
Integer.parseInt("123abc");    // Mixed alphanumeric
```

### Exception Handling Example:
```java
private static int safeParseInt(String input) {
    try {
        return Integer.parseInt(input.trim());
    } catch (NumberFormatException e) {
        System.out.println("NumberFormatException caught!");
        System.out.println("Input was: '" + input + "'");
        System.out.println("Error message: " + e.getMessage());
        return -1; // Return default value
    }
}
```

---

## Task 9: Print Total Bill

### Code Implementation
```java
private static void printTotalBill(float totalBill) {
    // Task 9: Display final bill
    System.out.println("\n" + "=".repeat(30));
    System.out.println("         FINAL BILL");
    System.out.println("=".repeat(30));
    System.out.printf("Total Amount: $%.2f\n", totalBill);
    System.out.println("=".repeat(30));
}
```

### Syntax Explanation
- `"=".repeat(30)` - Creates string with 30 equal signs
- `printf` with `%.2f` - Formats float to 2 decimal places
- String concatenation with `+` for formatting

---

## Task 11: Calculate Average Price

### Code Implementation
```java
private static float calculateAveragePrice() {
    // Task 11: Calculate average price of all items
    float sum = 0.0f;
    
    for (float price : unitPrices) {
        sum += price;
    }
    
    return sum / unitPrices.length;
}

private static void displayAveragePrice() {
    float average = calculateAveragePrice();
    System.out.printf("Average item price: $%.2f\n", average);
}
```

### Syntax Explanation
- `for (float price : unitPrices)` - Enhanced for loop (for-each)
- Automatically iterates through each element
- `sum / unitPrices.length` - Division for average calculation

---

## Task 12: Filter Items Below Certain Price

### Code Implementation
```java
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
        System.out.println("Invalid price format! Please enter a valid number.");
    }
}
```

### Syntax Explanation
- `Float.parseFloat()` - Converts string to float
- `boolean found = false` - Flag variable to track if items found
- `!found` - Logical NOT operator
- Conditional logic with `if` statements for filtering

---

## Task 13: Apply Discounts

### Code Implementation
```java
private static float applyDiscounts(float totalBill) {
    // Task 13: Apply discounts based on conditions
    float discountedBill = totalBill;
    String discountReason = "";
    
    if (totalBill >= 100.0f) {
        discountedBill = totalBill * 0.90f; // 10% discount
        discountReason = "10% discount for purchases over $100";
    } else if (totalBill >= 50.0f) {
        discountedBill = totalBill * 0.95f; // 5% discount
        discountReason = "5% discount for purchases over $50";
    }
    
    if (discountedBill < totalBill) {
        System.out.println("\nDiscount Applied: " + discountReason);
        System.out.printf("Original Bill: $%.2f\n", totalBill);
        System.out.printf("Discount: -$%.2f\n", totalBill - discountedBill);
        System.out.printf("Final Bill: $%.2f\n", discountedBill);
    }
    
    return discountedBill;
}
```

### Syntax Explanation
- `if-else if` - Conditional chain for multiple conditions
- `totalBill * 0.90f` - Multiplication for percentage calculation
- Comparison operators `>=` for threshold checking

---

## Task 14: Inventory Management

### Code Implementation
```java
public class GroceryStore {
    // Task 14: Add inventory tracking
    private static int[] inventory = {
        50, 30, 25, 20, 40,  // Initial stock quantities
        15, 10, 60, 45, 35,
        25, 30, 50, 20, 25
    };
    
    private static boolean checkInventory(int itemIndex, int requestedQuantity) {
        if (inventory[itemIndex] >= requestedQuantity) {
            return true;
        } else {
            System.out.printf("Sorry! Only %d units of %s available.\n", 
                            inventory[itemIndex], items[itemIndex]);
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
}
```

### Syntax Explanation
- `int[] inventory` - Integer array for stock quantities
- `inventory[itemIndex] -= soldQuantity` - Compound assignment for subtraction
- Ternary operator `condition ? value1 : value2` for conditional assignment
- Array parallel structure - same index across multiple arrays

---

## Complete Integration Example

### Modified processItemPurchase method with inventory:
```java
private static float processItemPurchase(String itemName) {
    int itemIndex = findItemIndex(itemName);
    
    if (itemIndex == -1) {
        System.out.println("Sorry, item '" + itemName + "' not available.");
        return 0.0f;
    }
    
    float unitPrice = unitPrices[itemIndex];
    System.out.printf("Found: %s - $%.2f per unit (Stock: %d)\n", 
                     items[itemIndex], unitPrice, inventory[itemIndex]);
    
    if (inventory[itemIndex] == 0) {
        System.out.println("Sorry, this item is out of stock!");
        return 0.0f;
    }
    
    int quantity = getQuantityInput();
    
    // Check inventory availability
    if (!checkInventory(itemIndex, quantity)) {
        return 0.0f;
    }
    
    // Update inventory
    updateInventory(itemIndex, quantity);
    
    float itemTotal = unitPrice * quantity;
    System.out.printf("Added: %d x %s = $%.2f\n", quantity, items[itemIndex], itemTotal);
    
    return itemTotal;
}
```

---

## Exception Handling Best Practices

### 1. Input Validation with Try-Catch
```java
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
```

### 2. Array Bounds Checking
```java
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
```

---

## Main Method with Menu System

### Complete main method:
```java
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
```

### Switch Statement Syntax
- `switch (variable)` - Tests variable against multiple values
- `case "value":` - Matches specific value
- `break;` - Exits switch block
- `default:` - Handles all unmatched cases

---

## Key Java Concepts Covered

1. **Arrays**: Declaration, initialization, accessing elements
2. **Loops**: `while`, `for`, enhanced for-each loop
3. **Methods**: Static methods, parameters, return values
4. **Exception Handling**: try-catch blocks, specific exceptions
5. **Input/Output**: Scanner class, formatted output
6. **Conditionals**: if-else, switch statements
7. **Data Types**: String, int, float, boolean
8. **Operators**: Arithmetic, logical, comparison, assignment

This complete tutorial covers all 14 tasks with practical examples, detailed syntax explanations, and robust exception handling including NumberFormatException scenarios.