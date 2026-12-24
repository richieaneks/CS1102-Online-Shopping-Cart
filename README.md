# Online Shopping Cart System (CS1102 – Unit 4)

A Java program modeling a basic e-commerce shopping cart using object-oriented programming principles: encapsulation, constructors, method overloading, and object lifecycle/garbage collection awareness.

## Features
- **`Product` class** with private fields (`productName`, `price`, `quantity`) and constructor validation to block negative values.
- **Overloaded cart methods:**
  - `addToCart()` / `addToCart(int units)`
  - `removeFromCart()` / `removeFromCart(int units)`
- **Summary output** via `displayProductInfo()`, printing unit price, quantity, subtotal, and returning the subtotal to compute the grand total.
- **Dereferencing for GC:** Sets `headset = null;` after removal and summary display to demonstrate heap object eligibility for automatic garbage collection.

## Project Structure
```text
.
├── OnlineShoppingCart.java
├── images/
│   ├── fig1-adding-products.png
│   ├── fig2-removing-product.png
│   └── fig3-final-summary.png
└── README.md
```

## How to Compile and Run
Requires Java Development Kit (JDK) installed.

```bash
javac OnlineShoppingCart.java
java OnlineShoppingCart
```

## Expected Summary Output
```text
Wireless Keyboard    | Qty: 1   | Unit Price: $45.00   | Subtotal: $45.00
Gaming Mouse         | Qty: 1   | Unit Price: $25.50   | Subtotal: $25.50
USB-C Headset        | Qty: 0   | Unit Price: $60.00   | Subtotal: $0.00
Grand Total: $70.50
```

## Screenshots

### 1. Adding Products to the Cart
![Adding products to the cart](images/fig1-adding-products.png)

### 2. Removing a Product
![Removing a product from the cart](images/fig2-removing-product.png)

### 3. Final Cart Summary
![Final cart summary output](images/fig3-final-summary.png)
