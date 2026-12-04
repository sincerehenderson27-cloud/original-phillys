# The Original Philly's Ordering System

A Java console-based point-of-sale (POS) application that allows customers to build and customize orders from The Original Philly's menu. Users can add sandwiches, drinks, and sides, review their order, calculate totals, and generate receipt files.

## Features

- Order Philly cheesesteaks and specialty sandwiches
- Choose sandwich sizes:
  - Half
  - Full
  - Giant
- Add drinks with multiple flavor options
- Add sides
- Calculate order totals
- Generate receipt files
- Object-Oriented Design using:
  - Inheritance
  - Encapsulation
  - Polymorphism
  - Enums

## Technologies Used

- Java
- IntelliJ IDEA
- Object-Oriented Programming (OOP)
- File I/O
- Collections Framework (ArrayList)

## Project Structure

```text
com.pluralsight
│
├── model
│   ├── Product
│   ├── Sandwich
│   ├── Drink
│   ├── Side
│   ├── Order
│   └── ReceiptManager
│
├── enums
│   ├── SandwichType
│   ├── DrinkFlavor
│   ├── Size
│   └── SpecialOption
│
└── ui
    ├── OrderScreen
    └── CheckoutScreen
```

## How It Works

### Create an Order

The user is presented with an ordering menu:

```text
1) Add Sandwich
2) Add Drink
3) Add Side
4) Checkout
0) Cancel Order
```

### Add Menu Items

Customers can:

- Select from multiple sandwich types
- Choose a sandwich size
- Add drinks
- Add sides

Each item is added to an active order.

### Checkout

At checkout, the application:

- Displays all ordered items
- Calculates the total cost
- Confirms the order
- Saves a receipt to a text file

Example:

```text
========== RECEIPT ==========

Cheesesteak
$12.99

Coke
$2.00

-----------------------------
Total: $14.99
```

## Receipt Generation

Receipts are stored as text files and contain:

- Order date/time
- Ordered items
- Individual item prices
- Total cost

Example file name:

```text
20261130-174530.txt
```

## OOP Concepts Demonstrated

### Inheritance

All menu items inherit from the `Product` base class.

```java
public class Sandwich extends Product
```

```java
public class Drink extends Product
```

### Polymorphism

Products are stored in a single collection:

```java
ArrayList<Product> products
```

Each product provides its own implementation of:

```java
public double getPrice()
```

### Encapsulation

Fields are private and accessed through getters and setters.

```java
private Size size;
```

### Enums

The application uses enums to represent fixed menu options.

```java
Size.HALF
Size.FULL
Size.GIANT
```

## Future Improvements

- Sandwich toppings customization
- Sales tax calculation
- Coupon and discount support
- Multiple sandwiches in one order
- Improved receipt formatting
- Unit testing with JUnit
- Persistent order storage using a database

## Author

**Sincere Henderson**

Java Developer | Software Engineering Student

GitHub: https://github.com/sincerehenderson27-cloud
