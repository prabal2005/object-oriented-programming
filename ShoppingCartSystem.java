class Product {
    // Static variable shared across all products
    static double discount = 5.0; // in percentage

    // Final variable for unique product ID
    final int productID;

    // Instance variables
    String productName;
    double price;
    int quantity;

    // Constructor using 'this'
    public Product(int productID, String productName, double price, int quantity) {
        this.productID = productID; // final variable assigned here
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    // Static method to update discount
    static void updateDiscount(double newDiscount) {
        discount = newDiscount;
        System.out.println("Discount updated to: " + discount + "%");
    }

    // Method to calculate total price after discount
    double calculateTotalPrice() {
        double total = price * quantity;
        double discountAmount = total * (discount / 100);
        return total - discountAmount;
    }

    // Method to display product details
    void displayDetails() {
        System.out.println("Product ID: " + productID);
        System.out.println("Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Total Price after Discount: " + calculateTotalPrice());
    }
}

public class ShoppingCartSystem {
    public static void main(String[] args) {
        // Creating Product objects
        Product p1 = new Product(101, "Laptop", 50000, 1);
        Product p2 = new Product(102, "Mouse", 800, 2);

        // Using instanceof before displaying details
        if (p1 instanceof Product) {
            System.out.println("\nProduct 1 Details:");
            p1.displayDetails();
        }

        if (p2 instanceof Product) {
            System.out.println("\nProduct 2 Details:");
            p2.displayDetails();
        }

        // Updating discount
        Product.updateDiscount(10.0);

        // Display details again with updated discount
        System.out.println("\nAfter updating discount:");
        p1.displayDetails();
        p2.displayDetails();
    }
}

