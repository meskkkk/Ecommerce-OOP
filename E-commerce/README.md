# E-Commerce System - Java OOP Project

A comprehensive console-based e-commerce system demonstrating core Object-Oriented Programming (OOP) principles including inheritance, encapsulation, and polymorphism.

## Table of Contents

- [Project Overview](#project-overview)
- [Features](#features)
- [OOP Concepts Demonstrated](#oop-concepts-demonstrated)
- [Class Structure](#class-structure)
- [How to Run](#how-to-run)
- [Usage Flow](#usage-flow)
- [Sample Products](#sample-products)
- [Future Enhancements](#future-enhancements)

## Project Overview

This project implements a simple e-commerce system where customers can:

- Register with their information (ID, name, address)
- Browse and add products to their shopping cart
- Calculate total price
- Place orders
- View order summaries

The system supports three types of products: Electronics, Clothing, and Books, each with their specific attributes.

## Features

### Core Functionality

- **Customer Registration**: Collect customer ID, name, and address
- **Product Catalog**: Pre-defined products (Smartphone, T-Shirt, OOP Book)
- **Shopping Cart Management**:
  - Add products to cart
  - Calculate total price
  - Dynamic array-based product storage
- **Order Processing**: Place orders and generate order summaries
- **Input Validation**: Automatic conversion of negative values to positive using `Math.abs()`

### Interactive Console Interface

- Menu-driven product selection
- Real-time cart total calculation
- Order confirmation workflow
- Detailed order summary display

## OOP Concepts Demonstrated

### 1. **Encapsulation**

- All class attributes are private
- Access provided through public getter and setter methods
- Data hiding ensures controlled access to object properties

```java
private int productId;
private String name;
private float price;

public int getProductId() {
    return productId;
}

public void setProductId(int productId) {
    this.productId = Math.abs(productId);
}
```

### 2. **Inheritance**

- Base class: `product`
- Derived classes: `BookProduct`, `ClothingProduct`, `ElectronicProduct`
- Each subclass inherits common product properties and adds specific attributes

```
product (base class)
    ├── BookProduct (author, publisher)
    ├── ClothingProduct (size, fabric)
    └── ElectronicProduct (brand, warrantyPeriod)
```

### 3. **Polymorphism**

- Product array stores different product types
- Common interface through base class methods
- Type-specific behavior in subclasses

### 4. **Composition**

- `Cart` contains an array of `product` objects
- `Order` is composed of cart information
- `Cart` has a reference to `Customer`

### 5. **Abstraction**

- Complex cart operations (add, remove, calculate) abstracted into simple methods
- Order creation abstracted through `placeOrder()` method

## Class Structure

### 1. `product` (Base Class)

**Attributes:**

- `productId` (int): Unique product identifier
- `name` (String): Product name
- `price` (float): Product price

**Methods:**

- Getters and setters for all attributes
- Constructor with validation (ensures positive values)

### 2. `BookProduct` (extends product)

**Additional Attributes:**

- `author` (String): Book author
- `publisher` (String): Book publisher

**Methods:**

- Getters and setters for book-specific attributes

### 3. `ClothingProduct` (extends product)

**Additional Attributes:**

- `size` (String): Clothing size (e.g., Small, Medium, Large)
- `fabric` (String): Fabric type (e.g., Cotton, Polyester)

**Methods:**

- Getters and setters for clothing-specific attributes

### 4. `ElectronicProduct` (extends product)

**Additional Attributes:**

- `brand` (String): Electronic brand name
- `warrantyPeriod` (int): Warranty period in years

**Methods:**

- Getters and setters for electronics-specific attributes

### 5. `Customer`

**Attributes:**

- `customerId` (int): Unique customer identifier
- `name` (String): Customer name
- `address` (String): Customer address

**Methods:**

- Getters and setters for all attributes
- Constructor with validation

### 6. `Cart`

**Attributes:**

- `customerId` (int): Associated customer ID
- `nProducts` (int): Number of products in cart
- `products[]` (product array): Array of products
- `count` (int): Internal counter for adding products

**Key Methods:**

- `addProduct(product)`: Adds a product to the cart
- `removeProduct(product, products[])`: Removes a specific product and returns updated array
- `calculatePrice()`: Calculates total price of all products in cart
- `placeOrder(orderId, cart)`: Creates and returns an Order object
- `isProductInArray(products[], product)`: Checks if product exists in array

**Algorithm Highlight - removeProduct():**

```
1. Check if array is null or empty
2. Create new array with size-1
3. Iterate through original array
4. Skip the product to be removed (first occurrence)
5. Copy all other products to new array
6. Update cart's product array and count
7. Return new array
```

### 7. `Order`

**Attributes:**

- `customerId` (int): Associated customer ID
- `orderId` (int): Unique order identifier
- `products[]` (product array): Products in the order
- `totalPrice` (float): Total order price

**Methods:**

- `printOrderInfo()`: Displays formatted order summary including:
  - Order ID
  - Customer ID
  - List of products with individual prices
  - Total price

### 8. `ECommerceSystem` (Main Class)

**Functionality:**

- Entry point of the application
- Handles user interaction flow
- Manages the complete shopping workflow:
  1. Customer registration
  2. Product selection and cart management
  3. Order placement
  4. Order confirmation

## How to Run

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Command line / Terminal access

### Compilation

```bash
cd "c:\MESK\projects\OOP project\E-commerce"
javac -d . *.java
```

### Execution

```bash
java e.commerce.ECommerceSystem
```

## Usage Flow

### Step-by-Step User Journey

1. **Welcome & Registration**

   ```
   Welcome to the E-Commerce System!
   Please enter your id: 101
   Please enter your name: John Doe
   Please enter your address: 123 Main St
   ```

2. **Cart Creation**

   ```
   How many products you want to add to your cart? 2
   ```

3. **Product Selection**

   ```
   Which product would you like to add? 1- Smartphone 2- T-Shirt 3- OOP
   Choice: 1
   ```

   - Repeat for number of products specified

4. **Order Placement**

   ```
   Your total is $619.89. Would you like to place the order? 1- Yes 2- No
   Choice: 1
   ```

5. **Order Summary**
   ```
   Here's your order's summary:
   Order ID: 1
   Customer ID: 101
   Products:
   smartphone - $599.9
   T-shirt - $19.99
   Total price: $619.89
   ```

## Sample Products

The system comes pre-loaded with three sample products:

| ID  | Name       | Type       | Price   | Specifications                              |
| --- | ---------- | ---------- | ------- | ------------------------------------------- |
| 1   | Smartphone | Electronic | $599.90 | Brand: Samsung, Warranty: 1 year            |
| 2   | T-shirt    | Clothing   | $19.99  | Size: Medium, Fabric: Cotton                |
| 3   | OOP        | Book       | $39.99  | Author: O'Reilly, Publisher: X Publications |

## Project Structure

```
E-commerce/
├── product.java              # Base product class
├── BookProduct.java          # Book product subclass
├── ClothingProduct.java      # Clothing product subclass
├── ElectronicProduct.java    # Electronics product subclass
├── Customer.java             # Customer information class
├── Cart.java                 # Shopping cart management
├── Order.java                # Order processing and display
├── ECommerceSystem.java      # Main application class
└── javafx-sdk-22.0.1/        # JavaFX SDK (for potential GUI enhancement)
```

## Design Patterns Used

1. **Factory Pattern** (Implicit): Product creation is centralized
2. **Composition Pattern**: Cart and Order compose products and customer data
3. **Value Object Pattern**: Product, Customer classes act as value objects

## Input Validation

The system implements robust validation:

- **Negative Value Protection**: All numeric inputs use `Math.abs()` to ensure positive values
- **Choice Validation**: Menu selections are validated with error messages
- **Loop-based Re-prompting**: Invalid inputs trigger re-prompts with decremented loop counters

## Code Quality Features

- **Defensive Programming**: Null checks in `removeProduct()` method
- **Clear Variable Naming**: Self-documenting code with descriptive names
- **Detailed Comments**: Complex algorithms (like product removal) are well-commented
- **Package Organization**: All classes organized under `e.commerce` package

## Future Enhancements

### Potential Improvements

1. **Product Management**
   - [ ] Dynamic product catalog (add/remove products at runtime)
   - [ ] Product inventory tracking
   - [ ] Product categories and filtering
   - [ ] Product search functionality

2. **Cart Enhancements**
   - [ ] Quantity management (multiple units of same product)
   - [ ] Product removal feature (currently commented out)
   - [ ] Cart persistence (save cart state)
   - [ ] Edit cart items

3. **Order Management**
   - [ ] Order history tracking
   - [ ] Order status management (Processing, Shipped, Delivered)
   - [ ] Order cancellation
   - [ ] Multiple orders per customer

4. **User Interface**
   - [ ] JavaFX GUI implementation (SDK already included)
   - [ ] Web interface
   - [ ] Mobile app integration

5. **Data Persistence**
   - [ ] Database integration (MySQL/PostgreSQL)
   - [ ] File-based storage (JSON/XML)
   - [ ] Customer and order history storage

6. **Additional Features**
   - [ ] User authentication and authorization
   - [ ] Payment processing integration
   - [ ] Discount codes and promotions
   - [ ] Product reviews and ratings
   - [ ] Multiple payment methods
   - [ ] Shipping cost calculation
   - [ ] Email notifications

7. **Code Improvements**
   - [ ] Implement interfaces (Sellable, Orderable)
   - [ ] Exception handling with custom exceptions
   - [ ] Unit testing (JUnit)
   - [ ] Logging framework integration
   - [ ] Generics for type safety
   - [ ] Collections framework (ArrayList instead of arrays)

## Learning Objectives Achieved

This project successfully demonstrates:

✅ **Class Design**: Multiple well-structured classes with clear responsibilities  
✅ **Inheritance**: Three-level inheritance hierarchy with base and derived classes  
✅ **Encapsulation**: Private attributes with controlled public access  
✅ **Polymorphism**: Product array handling different product types  
✅ **Composition**: Objects containing other objects (Cart contains Products)  
✅ **Constructor Usage**: Parameterized constructors in all classes  
✅ **Method Design**: Cohesive methods with single responsibilities  
✅ **Array Manipulation**: Dynamic array operations (add, remove)  
✅ **User Input Handling**: Scanner class for interactive console input  
✅ **Business Logic**: Real-world e-commerce workflow implementation

## Technical Specifications

- **Language**: Java
- **Java Version**: Compatible with Java 8+
- **Package**: `e.commerce`
- **UI Type**: Console-based (CLI)
- **Data Storage**: In-memory (runtime only)
- **External Dependencies**: JavaFX SDK 22.0.1 (included, not currently used)

## Author Notes

This project serves as an excellent foundation for understanding OOP principles in Java. The commented-out code sections (particularly in `ClothingProduct.java` and `ECommerceSystem.java`) suggest features that were considered or are being developed, such as:

- Enhanced product removal functionality
- Multiple product deletion
- Product existence validation before removal

These commented sections provide insight into the iterative development process and potential areas for expansion.

## License

This is an educational project. Feel free to use, modify, and learn from this code.

---

**Note**: This project uses JavaFX SDK 22.0.1, which suggests potential plans for a graphical user interface. The SDK is included in the project structure but not currently utilized in the console-based implementation.
