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
