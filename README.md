# Jinbo Order Processing System

A simple, terminal-based e-commerce order processing system built in **core Java**, designed to demonstrate 8 classic Object-Oriented Design Patterns working together in one real workflow: placing an order.

No frameworks, no database — just plain Java, a `HashMap` for storage, and clean, beginner-friendly code with one class/pattern per file.

---

## Features

- Browse products by category (Automotive, Electronics, Groceries, Clothing, Books) with fixed, predefined prices
- Build an order step by step: items, shipping address, shipping method, optional gift wrap
- Loyalty discount tiers based on order history: **None → Bronze (5%) → Silver (10%) → Gold (20%)**
- Multiple payment types: Credit Card, Cash, Wallet
- Automatic tax calculation via a shared app-wide config
- Email + SMS notifications on every order status change
- Shipping handled through a wrapped legacy-style third-party API
- View all orders, view by ID, update status, view a specific customer's order history
- Editable settings menu (tax rate, currency)

---

## Design Patterns Used

| Pattern | File | Purpose |
|---|---|---|
| **Singleton** | `Singleton.java` | One shared config (tax rate, currency, store name) across the whole app |
| **Factory** | `Factory.java` | Creates the right `Payment` object (Credit Card / Cash / Wallet) without exposing `new` calls |
| **Builder** | `Builder.java` | Constructs an `Order` step by step instead of a messy multi-parameter constructor |
| **Strategy** | `Strategy.java` | Swaps discount logic based on customer loyalty tier |
| **Repository** | `Repository.java` | Saves/retrieves orders through a single access point (currently backed by a `HashMap`) |
| **Observer** | `Observer.java` | Notifies Email + SMS services whenever an order's status changes |
| **Adapter** | `Adapter.java` | Wraps an awkward legacy `ThirdPartyShippingAPI` to fit the app's clean `ShippingService` interface |
| **Facade** | `Facade.java` | One `placeOrder()` call that ties Builder, Strategy, Factory, Repository, Observer, and Adapter together |

Each pattern file includes inline comments explaining the problem it solves and what the code would look like without it.

---

## Project Structure

```
src/
├── Main.java        # Terminal menu, program entry point
├── Catalog.java      # Predefined products grouped by category
├── Singleton.java     # ConfigManager
├── Factory.java      # PaymentFactory
├── Builder.java      # OrderBuilder + Order + OrderItem
├── Strategy.java      # DiscountStrategy (loyalty tiers)
├── Repository.java    # OrderRepository
├── Observer.java      # Order status notifications
├── Adapter.java       # Legacy shipping API wrapper
└── Facade.java        # OrderFacade
```

---

## How to Run

```bash
cd src
javac *.java
java Main
```

---

## Sample Flow

1. Choose **"Place a New Order"**
2. Pick a category → pick a product → enter quantity (repeat as needed)
3. Enter shipping address, shipping method, and optional gift wrap
4. Choose a payment method
5. The system automatically applies your discount tier + tax, charges payment, saves the order, sends notifications, and ships it — all in one step

---

## Notes

This project was built as a learning exercise to practice applying multiple design patterns together in a single, cohesive codebase rather than in isolation.
