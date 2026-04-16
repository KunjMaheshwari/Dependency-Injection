# Dependency Injection in Java

This repository contains a simple, conceptual demonstration of the **Dependency Injection (DI)** design pattern using core Java. It highlights how to decouple classes and properly supply their dependencies, leading to code that is easier to test, maintain, and scale.

## About the Project

Dependency Injection is a core concept of Inversion of Control (IoC), where the responsibility of creating an object's dependencies is handed over to an external entity, rather than the object creating them itself.

In this example, the `UserService` relies on a `NotificationService` to send welcome messages after a user is registered. Instead of hardcoding a specific notification method (like Email or SMS) inside `UserService`, the dependency is injected via its constructor.

## Concepts Demonstrated

- **Constructor Injection:** The dependency (`NotificationService`) is provided to the `UserService` through its constructor.
- **Interface Segregation and Polymorphism:** The `UserService` interacts with the `NotificationService` interface rather than a concrete implementation. This allows you to easily swap the `EmailNotificationService` with another implementation (e.g., `SmsNotificationService`) without modifying the `UserService`.
- **Inversion of Control (IoC):** The `Main` class acts as the "injector" or "container," assembling the objects and wiring the dependencies together.

## Code Structure

- **`NotificationService` (Interface):** Defines the contract for sending notifications.
- **`EmailNotificationService` (Class):** A concrete implementation of `NotificationService` that handles sending emails.
- **`UserService` (Class):** The class containing business logic (user registration) that depends on a `NotificationService`.
- **`Main` (Class):** The entry point of the application that instantiates the exact services to be used and injects them where needed.

## How to Run

1. Ensure you have the Java Development Kit (JDK) installed on your system.
2. Open a terminal and navigate to the root directory of this repository.
3. Compile the Java file:
   ```bash
   javac Main.java
   ```
4. Run the compiled application:
   ```bash
   java Main
   ```

### Expected Output

```
User registered: Kunj
Email send: Welcome Kunj
```
