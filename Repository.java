// ============================================================
// PATTERN: Repository
// PROBLEM SOLVED: We need to save and find orders somewhere.
//                 Without a repository, saving/loading logic would be
//                 scattered all over the place. If we later switch from
//                 a HashMap to a real database, we'd only change this
//                 ONE class instead of hunting through the whole project.
// WITHOUT THIS PATTERN:
//   HashMap<Integer, Order> orders = new HashMap<>();
//   orders.put(order.getId(), order); // duplicated in many classes
// ============================================================

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Repository {

    //acts like db and store data no accessible when the file is closed
    private Map<Integer, Order> orderStorage = new HashMap<>();
    public void save(Order order) {
        orderStorage.put(order.getOrderId(), order);
        System.out.println("[Repository] Order #" + order.getOrderId() + " saved.");
    }
    public Order findById(int orderId) {
        Order order = orderStorage.get(orderId);
        if (order == null) {
            System.out.println("[Repository] Order #" + orderId + " not found.");
        }
        return order;
    }
    public List<Order> findAll() {
        return new ArrayList<>(orderStorage.values());
    }
    public List<Order> findByCustomer(String customerName) {
        List<Order> result = new ArrayList<>();
        for (Order o : orderStorage.values()) {
            if (o.getCustomerName().equalsIgnoreCase(customerName)) {
                result.add(o);
            }
        }
        return result;
    }

    //used to calculate how much order the customer has made
    public int countByCustomer(String customerName) {
        return findByCustomer(customerName).size();
    }
    public void updateStatus(int orderId, String newStatus) {
        Order order = findById(orderId);
        if (order != null) {
            order.setStatus(newStatus);
            System.out.println("[Repository] Order #" + orderId + " status updated to: " + newStatus);
        }
    }
    public void printAllOrders() {
        if (orderStorage.isEmpty()) {
            System.out.println("[Repository] No orders found.");
            return;
        }
        System.out.println("=== All Orders in System ===");
        for (Order o : orderStorage.values()) {
            o.printOrder();
            System.out.println();
        }
    }
}
