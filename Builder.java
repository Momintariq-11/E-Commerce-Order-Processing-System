// ============================================================
// PATTERN: Builder
// PROBLEM SOLVED: An Order has many fields (items, address, gift wrap, etc.)
//                 and not all of them are required. Without a builder, the
//                 constructor would have a ton of parameters and it becomes
//                 hard to remember what goes where.
// WITHOUT THIS PATTERN:
//   new Order("Ali", items, "123 Street", true, "standard")
//   -- confusing! What does 'true' mean here?
// WITH BUILDER:
//   new Builder("Ali").addItem(product, 2).setShippingAddress(addr).withGiftWrap().build()
//   -- reads like plain English!
// ============================================================

import java.util.ArrayList;
import java.util.List;

class OrderItem {
    //access of catalog
    Catalog.Product product;
    int qty;
//access the catalog
    public OrderItem(Catalog.Product product, int qty) {
        this.product = product;
        this.qty = qty;
    }

    public double getSubtotal() {
        return product.price * qty;
    }

    public String toString() {
        return qty + "x " + product.name + " (" + product.category + ") @ $"
                + String.format("%.2f", product.price);
    }
}

// The finished Order object built by Builder
class Order {
    private static int counter = 1;

    private int orderId;
    private String customerName;
    private List<OrderItem> items;
    private String shippingAddress;
    private boolean giftWrap;
    private String shippingMethod;
    private String status;
    private double totalAmount;
//only builder can access it and call it  no one else can
    Order(String customerName, List<OrderItem> items, String shippingAddress,
          boolean giftWrap, String shippingMethod) {
        this.orderId = counter++;
        this.customerName = customerName;
        this.items = items;
        this.shippingAddress = shippingAddress;
        this.giftWrap = giftWrap;
        this.shippingMethod = shippingMethod;
        this.status = "Placed";
        this.totalAmount = calculateTotal();
    }

    private double calculateTotal() {
        double sum = 0;
        for (OrderItem item : items) {
            sum += item.getSubtotal();
        }
        if (giftWrap) sum += 5.00; // gift wrap fee
        return sum;
    }

    public int getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public List<OrderItem> getItems() { return items; }
    public String getShippingAddress() { return shippingAddress; }
    public boolean isGiftWrap() { return giftWrap; }
    public String getShippingMethod() { return shippingMethod; }
    public String getStatus() { return status; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double amount) { this.totalAmount = amount; }
    public void setStatus(String status) { this.status = status; }

    public void printOrder() {
        System.out.println("--- Order #" + orderId + " ---");
        System.out.println("Customer : " + customerName);
        System.out.println("Address  : " + shippingAddress);
        System.out.println("Shipping : " + shippingMethod);
        System.out.println("Gift Wrap: " + (giftWrap ? "Yes (+$5.00)" : "No"));
        System.out.println("Items:");
        for (OrderItem item : items) {
            System.out.println("  " + item);
        }
        System.out.println("Status   : " + status);
        System.out.printf("Total    : $%.2f%n", totalAmount);
    }
}

public class Builder {
    private String customerName;
    private List<OrderItem> items = new ArrayList<>();
    private String shippingAddress = "Not provided";
    private boolean giftWrap = false;
    private String shippingMethod = "Standard";

    public Builder(String customerName) {
        this.customerName = customerName;
    }
    //it also access the items in catalog
    public Builder addItem(Catalog.Product product, int qty) {
        items.add(new OrderItem(product, qty));
        return this;
    }
    public Builder setShippingAddress(String address) {
        this.shippingAddress = address;
        return this;
    }
    public Builder withGiftWrap() {
        this.giftWrap = true;
        return this;
    }
    public Builder setShippingMethod(String method) {
        this.shippingMethod = method;
        return this;
    }
    public Order build() {
        if (items.isEmpty()) {
            System.out.println("[Builder] Warning: Order has no items!");
        }
        return new Order(customerName, items, shippingAddress, giftWrap, shippingMethod);
    }
}
