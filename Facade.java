// ============================================================
// PATTERN: Facade
// PROBLEM SOLVED: Placing an order involves many steps: build the order,
//                 apply discount, add tax, process payment, save it, ship
//                 it, notify observers. Without a facade, the main code
//                 would have to know about and call all these systems in
//                 the right order every single time.
// WITHOUT THIS PATTERN:
//   Order o = builder.build();
//   discount.applyDiscount(o.getTotalAmount());
//   payment.pay(o.getTotalAmount());
//   repo.save(o);
//   shipping.ship(o);
//   observer.notifyObservers(o, "Placed");
//   -- the calling code knows too much and is easy to get wrong
// WITH FACADE: Just call facade.placeOrder(...) and it handles everything.
// ============================================================

public class Facade {
    private Repository repository;
    private Observer observer;
    private ShippingService shippingService;
    public Facade(Repository repository, Observer observer, ShippingService shippingService) {
        this.repository = repository;
        this.observer = observer;
        this.shippingService = shippingService;
    }
    public Order placeOrder(Builder orderBuilder, String paymentType, String paymentDetail) {
        //it builds the order
        Order order = orderBuilder.build();
        System.out.println("==============================");
        System.out.println(" Processing Order for: " + order.getCustomerName());
        System.out.println("==============================");
        //calculate how mch the order the customer has done for the tier to increase
        int previousOrders = repository.countByCustomer(order.getCustomerName());
        int thisOrderNumber = previousOrders + 1;
        DiscountStrategy discount = Strategy.getStrategy(thisOrderNumber);
        System.out.println("[Facade] Customer order #" + thisOrderNumber
                + " | Tier: " + discount.getTierName());

        //applies discount then tax from the Singleton class
        double originalTotal = order.getTotalAmount();
        double discountedTotal = discount.applyDiscount(originalTotal);
        Singleton config = Singleton.getInstance();
        double tax = discountedTotal * config.getTaxRate();
        double finalTotal = discountedTotal + tax;
        System.out.printf("[Facade] Subtotal: $%.2f | Tax (%.0f%%): $%.2f | Final: $%.2f%n",
                discountedTotal, config.getTaxRate() * 100, tax, finalTotal);
        order.setTotalAmount(finalTotal);
        Payment payment = Factory.createPayment(paymentType, paymentDetail);
        payment.pay(finalTotal);
        repository.save(order);
        observer.notifyObservers(order, "Placed");
        shippingService.ship(order);
        observer.notifyObservers(order, "Shipped");
        System.out.println("[Facade] Order #" + order.getOrderId() + " successfully processed!");
        return order;
    }
}
