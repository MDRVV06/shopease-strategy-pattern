# ShopEase - Strategy Design Pattern

## Description
ShopEase is a simple Java project that demonstrates the **Strategy Design Pattern** using different payment methods.

The project allows the client to choose a payment strategy at runtime without changing the `ShoppingCart` class.

## Design Pattern
**Strategy Pattern**

The Strategy Pattern defines a family of algorithms, places each algorithm in a separate class, and allows the client to choose between them.

In this project, the different payment methods are the strategies.

## Pattern Structure
- **Strategy:** `PaymentStrategy`
- **Concrete Strategies:**
  - `CreditCardPayment`
  - `PayPalPayment`
  - `CryptoWalletPayment`
  - `CashOnDeliveryPayment`
- **Context:** `ShoppingCart`
- **Client:** `ShopEaseDemo`
- **Supporting Class:** `Item`

## Project Files
- `PaymentStrategy.java`
- `CreditCardPayment.java`
- `PayPalPayment.java`
- `CryptoWalletPayment.java`
- `CashOnDeliveryPayment.java`
- `Item.java`
- `ShoppingCart.java`
- `JavaApplication57.java`

## How It Works
1. The client creates an `Item`.
2. The client selects a payment strategy.
3. The selected strategy is passed to `ShoppingCart`.
4. `ShoppingCart` calls the `pay()` method through the `PaymentStrategy` interface.
5. The selected Concrete Strategy performs the payment behavior.

## Example
```java
PaymentStrategy payment = new CreditCardPayment();

ShoppingCart cart = new ShoppingCart(payment);

Item item = new Item("Headphones", 50.0);

cart.checkout(item);
```

The payment method can be changed by using another class that implements `PaymentStrategy`.

```java
payment = new PayPalPayment();

cart = new ShoppingCart(payment);
```

## Why We Used Strategy
We selected the Strategy Pattern because the project has multiple ways to perform the same operation: payment.

Each payment method has its own implementation, while `ShoppingCart` depends only on the `PaymentStrategy` interface.

This keeps the code simple and makes it easier to add another payment method later.

## Team Members
- Ahmad Odeh
- Mohammed Ziad
- Ayham Abulawi
- Rasmi Kamel

## Course
Programming Design Patterns

**Instructor:** Dr. Issam Jebreen
