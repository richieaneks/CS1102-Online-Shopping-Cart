// Complete runnable program: OnlineShoppingCart.java
class Product {
    private String productName;
    private double price;
    private int quantity;

    public Product(String productName, double price, int quantity) {
        this.productName = productName;
        this.price = (price >= 0) ? price : 0.0;
        this.quantity = (quantity >= 0) ? quantity : 0;
    }

    public void addToCart() {
        addToCart(1);
    }

    public void addToCart(int units) {
        if (units > 0) {
            this.quantity += units;
            System.out.printf("Added %d x %s ($%.2f each) | Cart Qty: %d%n",
                    units, productName, price, quantity);
        }
    }

    public void removeFromCart() {
        removeFromCart(1);
    }

    public void removeFromCart(int units) {
        if (units > 0 && units <= this.quantity) {
            this.quantity -= units;
            System.out.printf("Removed %d x %s | Remaining Cart Qty: %d%n",
                    units, productName, quantity);
        }
    }

    public double displayProductInfo() {
        double subtotal = price * quantity;
        System.out.printf("%-20s | Qty: %-3d | Unit Price: $%-7.2f | Subtotal: $%.2f%n",
                productName, quantity, price, subtotal);
        return subtotal;
    }
}

public class OnlineShoppingCart {
    public static void main(String[] args) {
        Product keyboard = new Product("Wireless Keyboard", 45.00, 0);
        Product mouse = new Product("Gaming Mouse", 25.50, 0);
        Product headset = new Product("USB-C Headset", 60.00, 0);

        System.out.println("=== 1. ADDING PRODUCTS TO CART ===");
        keyboard.addToCart();
        mouse.addToCart(2);
        headset.addToCart(1);

        System.out.println("\n=== 2. REMOVING A PRODUCT FROM CART ===");
        mouse.removeFromCart();
        headset.removeFromCart(1);

        System.out.println("\n=== 3. FINAL CART SUMMARY ===");
        double grandTotal = 0.0;
        grandTotal += keyboard.displayProductInfo();
        grandTotal += mouse.displayProductInfo();
        grandTotal += headset.displayProductInfo();
        System.out.printf("Grand Total: $%.2f%n", grandTotal);

        headset = null; // Dereference removed product for garbage collection
    }
}