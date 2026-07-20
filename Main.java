//Major Task: E-Commerce Order Processing System
//Combine everything into one coherent project.
//Requirements
//ConfigManager (Singleton) holds app wide settings like taxRate and currency (done)
//PaymentFactory (Factory) creates CreditCardPayment, CashPayment, or WalletPayment based on user selection
//OrderBuilder (Builder) constructs an Order with items, shipping address, and optional gift wrap
//DiscountStrategy (Strategy) applies different discount logic depending on customer loyalty tier (on the first order the rank is nothing as the user order more stuff the rank increases then on 2 -4 order the rank increases to bronze then to silver and the last rank is gold the highest rank discount upto 20%
//OrderRepository (Repository) saves and retrieves orders, backed by an in memory HashMap for now
//OrderObserver (Observer) notifies both an EmailService and an SMSService whenever an order status changes (placed, shipped, delivered)
//Wrap an old ThirdPartyShippingAPI (with an awkward method signature you can't change) using an Adapter so it fits your app's ShippingService interface
//Build an OrderFacade with one method placeOrder() that internally uses the builder, applies the discount strategy, processes payment through the factory, saves via the repository, and triggers observers, all in one clean cal

//Deliverables
//Full working driver code that places 2-3 orders with different customers, payment types, and discount tiers
//A short written note (in comments): for each pattern used, explain what problem it solved and what the code would have looked like without it

import java.util.List;
import java.util.Scanner;

public class Main {
//repository
    static Repository repository = new Repository();
    static Observer observer = new Observer();
    static ShippingService shippingService = new Adapter();
    static Facade facade = new Facade(repository, observer, shippingService);
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        //observer 1
        observer.addObserver(new EmailService());
        observer.addObserver(new SMSService());
//singleton1
        Singleton config = Singleton.getInstance();
        System.out.println("============================================");
        System.out.println("   Welcome to " + config.getStoreName() + " Order System");
        System.out.println("============================================");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case 1:
                    placeOrderFlow();
                    break;
                case 2:
                    viewAllOrders();
                    break;
                case 3:
                    viewOrderById();
                    break;
                case 4:
                    updateOrderStatus();
                    break;
                case 5:
                    viewCustomerOrders();
                    break;
                case 6:
                    viewSettings();
                    break;
                case 7:
                    running = false;
                    System.out.println("Thank you for using " + config.getStoreName() + ". Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }

    static void printMainMenu() {
        System.out.println("============ MAIN MENU ============");
        System.out.println(" 1. Place a New Order");
        System.out.println(" 2. View All Orders");
        System.out.println(" 3. View Order by ID");
        System.out.println(" 4. Update Order Status");
        System.out.println(" 5. View Customer Orders");
        System.out.println(" 6. View Settings");
        System.out.println(" 7. Exit");
        System.out.println("===================================");
    }
    // this extract the items from the catalog through builder
    //builder
    static void placeOrderFlow() {
        System.out.println("\n--- Place New Order ---");
        System.out.print("Enter customer name: ");
        String name = sc.nextLine().trim();
        Builder orderBuilder = new Builder(name);
        boolean addingItems = true;
        while (addingItems) {
            List<String> categories = Catalog.getCategories();
            System.out.println("\nCategories:");
            for (int i = 0; i < categories.size(); i++) {
                System.out.println(" " + (i + 1) + ". " + categories.get(i));
            }
            System.out.println(" 0. Done adding items");
            int catChoice = readInt("Choose a category: ");
            if (catChoice == 0) {
                addingItems = false;
                continue;
            }
            if (catChoice < 1 || catChoice > categories.size()) {
                System.out.println("Invalid category.");
                continue;
            }

            //shows products in their categories
            String category = categories.get(catChoice - 1);
            List<Catalog.Product> productList = Catalog.getProductsByCategory(category);
            System.out.println("\n-- " + category + " --");
            for (Catalog.Product p : productList) {
                System.out.println("   " + p);
            }

            int productId = readInt("Enter product ID to add: ");
            Catalog.Product chosen = Catalog.getProductById(productId);

            if (chosen == null || !chosen.category.equalsIgnoreCase(category)) {
                System.out.println("Invalid product ID.");
                continue;
            }

            int qty = readInt("Enter quantity: ");
            if (qty <= 0) {
                System.out.println("Quantity must be at least 1.");
                continue;
            }

            orderBuilder.addItem(chosen, qty);
            System.out.println("Added: " + qty + "x " + chosen.name);
        }
        System.out.print("Enter shipping address: ");
        String address = sc.nextLine().trim();
        orderBuilder.setShippingAddress(address);

        System.out.println("Shipping methods: 1) Standard  2) Express");
        int shipChoice = readInt("Choose (1 or 2): ");
        orderBuilder.setShippingMethod(shipChoice == 2 ? "Express" : "Standard");

        System.out.print("Add gift wrap? (+$5.00) [yes/no]: ");
        String giftChoice = sc.nextLine().trim();
        if (giftChoice.equalsIgnoreCase("yes")) {
            orderBuilder.withGiftWrap();
        }

        // fcatory
        System.out.println("Payment types: 1) Credit Card  2) Cash  3) Wallet");
        int payChoice = readInt("Choose payment: ");
        String payType;
        String payDetail = "";

        if (payChoice == 1) {
            payType = "credit";
            System.out.print("Enter card number: ");
            payDetail = sc.nextLine().trim();
        } else if (payChoice == 3) {
            payType = "wallet";
            System.out.print("Enter wallet ID: ");
            payDetail = sc.nextLine().trim();
        } else {
            payType = "cash";
        }

        // strategy
        int prevOrders = repository.countByCustomer(name);
        System.out.println("[Info] " + name + " has placed " + prevOrders + " order(s) before.");
        System.out.println("[Info] Current tier: " + Strategy.getTierName(prevOrders + 1));

        // places the order through the Facade
        Order placed = facade.placeOrder(orderBuilder, payType, payDetail);

        System.out.println("\nOrder summary:");
        placed.printOrder();
    }

    static void viewAllOrders() {
        System.out.println("\n--- All Orders ---");
        repository.printAllOrders();
    }

    static void viewOrderById() {
        int id = readInt("\nEnter Order ID: ");
        Order o = repository.findById(id);
        if (o != null) {
            System.out.println();
            o.printOrder();
        }
    }

    static void updateOrderStatus() {
        int id = readInt("\nEnter Order ID to update: ");
        Order o = repository.findById(id);
        if (o == null) return;

        System.out.println("Current status: " + o.getStatus());
        System.out.println("1) Placed  2) Shipped  3) Delivered  4) Cancelled");
        int choice = readInt("New status: ");

        String newStatus;
        switch (choice) {
            case 1: newStatus = "Placed"; break;
            case 2: newStatus = "Shipped"; break;
            case 3: newStatus = "Delivered"; break;
            case 4: newStatus = "Cancelled"; break;
            default:
                System.out.println("Invalid choice.");
                return;
        }

        // observer
        observer.notifyObservers(o, newStatus);
        repository.save(o);
    }

    static void viewCustomerOrders() {
        System.out.print("\nEnter customer name: ");
        String name = sc.nextLine().trim();

        List<Order> orders = repository.findByCustomer(name);
        if (orders.isEmpty()) {
            System.out.println("No orders found for " + name + ".");
            return;
        }

        System.out.println("\n--- Orders for " + name + " ---");
        for (Order o : orders) {
            o.printOrder();
            System.out.println();
        }

        int total = orders.size();
        System.out.println("Total orders: " + total);
        System.out.println("Current tier: " + Strategy.getTierName(total));

        if (total < 2)       System.out.println("Next tier (Bronze) in " + (2 - total) + " more order(s)");
        else if (total < 5)  System.out.println("Next tier (Silver) in " + (5 - total) + " more order(s)");
        else if (total < 10) System.out.println("Next tier (Gold) in " + (10 - total) + " more order(s)");
        else                 System.out.println("Already at the highest tier: Gold!");
    }

    // Singleton 2
    static void viewSettings() {
        System.out.println();
        Singleton.getInstance().printSettings();

        System.out.print("\nDo you want to change settings? [y/n]: ");
        String ans = sc.nextLine().trim();
        if (!ans.equalsIgnoreCase("y")) return;

        System.out.println("1) Change Tax Rate");
        System.out.println("2) Change Currency");
        System.out.println("3) Back");
        int choice = readInt("Choose: ");

        if (choice == 1) {
            double newTax = readDouble("Enter new tax rate (e.g. 0.08 for 8%): ");
            Singleton.getInstance().setTaxRate(newTax);
            System.out.println("Tax rate updated to " + (newTax * 100) + "%");
        } else if (choice == 2) {
            System.out.print("Enter currency (e.g. USD, EUR, PKR): ");
            String cur = sc.nextLine().trim();
            Singleton.getInstance().setCurrency(cur);
            System.out.println("Currency updated to " + cur);
        }
    }
    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
