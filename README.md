# 🛒 E-Commerce Management System

## 1. Project Overview

The **E-Commerce Management System** is a console-based application developed using Java. It is designed to manage basic online shopping operations through a simple and user-friendly console interface.

The application provides shopping functionalities such as customer management, product browsing, shopping cart management, order processing, and payment operations.

This project demonstrates the practical implementation of Core Java, Object-Oriented Programming (OOP) concepts, and modular programming.

## 2. Project Objectives

- To develop an online shopping application using Core Java.
- To implement Object-Oriented Programming concepts.
- To manage customer and administrator operations.
- To provide product and shopping cart management.
- To implement order processing and payment functionality.
- To improve Java programming and problem-solving skills.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Programming language |
| Core Java | Application development |
| OOP Concepts | Object-oriented design |
| Collections Framework | Data management |
| Exception Handling | Error handling |
| Eclipse IDE | Development environment |

## 4. Key Features

### Customer Management
- Customer Registration
- Customer Login
- View Available Products
- Search Products

### Product Management
- Add Products
- View Products
- Update Product Details
- Manage Product Information

### Shopping Cart Management
- Add Products to Cart
- Remove Products from Cart
- Update Product Quantities
- Calculate Total Amount

### Order Management
- Place Orders
- Manage Order Details
- View Order Information

### Payment Management
- UPI Payment
- Card Payment
- Cash on Delivery

### Admin Management
- Admin Login
- Manage Products
- Update Product Information
- Manage Inventory
- View Customer Orders

## 5. System Architecture

The application follows a modular architecture to organize different functionalities.

The main layers include:

- **Main Layer:** Handles application execution and user interaction.
- **Model Layer:** Represents application entities and their properties.
- **Service Layer:** Handles business logic and application operations.
- **Payment Layer:** Manages different payment methods.

## 6. Project Structure

```text
ECommerceManagementSystem/
│
├── src/
│   │
│   ├── main/
│   │   └── Main.java
│   │
│   ├── model/
│   │
│   ├── service/
│   │
│   └── payment/
│
├── .classpath
├── .project
└── README.md
```

## 7. OOP Concepts Implemented

The project demonstrates the following Object-Oriented Programming concepts:

- **Encapsulation:** Protecting data using private variables and getter/setter methods.
- **Inheritance:** Reusing properties and methods through parent and child classes.
- **Polymorphism:** Supporting different implementations of common operations.
- **Abstraction:** Hiding implementation details and exposing essential functionality.
- **Constructors:** Initializing objects during object creation.

## 8. Data Storage

This version of the application uses Java objects and in-memory data management.

The application does not currently use a database for permanent storage.

Data maintained during execution may be lost when the application terminates.

## 9. Application Workflow

### Customer Workflow

Registration → Login → View Products → Search Products → Add to Cart → View Cart → Checkout → Select Payment Method → Place Order.

### Admin Workflow

Admin Login → View Products → Add or Update Products → Manage Inventory → View Orders → Logout.

## 10. How to Run the Project

### Prerequisites

Before running the application, make sure you have:

- Java Development Kit (JDK) installed.
- Eclipse IDE installed.
- Basic Java environment configuration.

### Execution Steps

**Step 1:** Download or clone the project repository from GitHub.

**Step 2:** Open Eclipse IDE.

**Step 3:** Navigate to:

`File → Import`

**Step 4:** Select:

`General → Existing Projects into Workspace`

Click **Next**.

**Step 5:** Browse and select the downloaded project folder.

**Step 6:** Click **Finish** to import the project.

**Step 7:** Expand the project in Package Explorer.

**Step 8:** Open the `main` package.

**Step 9:** Open the `Main.java` file.

**Step 10:** Right-click inside the Java file and select:

`Run As → Java Application`

**Step 11:** The application will execute in the Eclipse Console.

**Step 12:** Follow the displayed instructions to interact with the application.

**Note:** Ensure that the JDK is properly configured in Eclipse and the main class contains the `main()` method.

## 11. Future Enhancements

The following features can be considered for future development:

- Integrate MySQL database for permanent data storage.
- Develop a web-based user interface.
- Implement secure authentication.
- Integrate online payment gateway services.
- Add product image management.
- Implement advanced order tracking.

## 12. Conclusion

The E-Commerce Management System provides a practical understanding of Java application development and Object-Oriented Programming concepts.

It demonstrates how different modules can work together to manage basic shopping operations, including customers, products, shopping carts, orders, and payments.

## 13. Author

**Potnuru Niharika**

B.Tech – Computer Science and Engineering

Project: E-Commerce Management System

**Development Environment:** Eclipse IDE

---

⭐ Thank you for exploring the E-Commerce Management System!
