// ============================================================
// PATTERN: Observer
// PROBLEM SOLVED: When an order status changes, we need to notify
//                 Email AND SMS services. Without observer, the order
//                 processing code would directly call EmailService and
//                 SMSService, tightly coupling them together. Adding a
//                 new notification type (e.g. push notification) means
//                 touching the core order code every time.
// WITHOUT THIS PATTERN:
//   emailService.sendEmail(order);
//   smsService.sendSMS(order);
//   -- called directly, hard to add/remove notification types
// WITH OBSERVER: Order status change is announced once, and every
//                registered listener reacts on its own.
// ============================================================

import java.util.ArrayList;
import java.util.List;
interface OrderObserver {
    void onStatusChange(Order order, String newStatus);
}
class EmailService implements OrderObserver {
    public void onStatusChange(Order order, String newStatus) {
        System.out.println("[Email] Sending email  " + order.getCustomerName()
                + ": Your order #" + order.getOrderId()
                + " is now '" + newStatus + "'.");
    }
}
class SMSService implements OrderObserver {
    public void onStatusChange(Order order, String newStatus) {
        System.out.println("[SMS] Sending SMS  " + order.getCustomerName()
                + ": Order #" + order.getOrderId()
                + " status -> " + newStatus);
    }
}
//it notifies the customer if order status
public class Observer {
    private List<OrderObserver> observers = new ArrayList<>();
    public void addObserver(OrderObserver obs) {
        observers.add(obs);
    }
    public void removeObserver(OrderObserver obs) {
        observers.remove(obs);
    }
    // Call this whenever an order status changes
    public void notifyObservers(Order order, String newStatus) {
        order.setStatus(newStatus);
        System.out.println("[Observer] Order #" + order.getOrderId()
                + " status changed to: " + newStatus);
        for (OrderObserver obs : observers) {
            obs.onStatusChange(order, newStatus);
        }
    }
}
