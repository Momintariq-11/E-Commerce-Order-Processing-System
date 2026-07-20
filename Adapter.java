// ============================================================
// PATTERN: Adapter
// PROBLEM SOLVED: We have a ThirdPartyShippingAPI we can't change
//                 (imagine it's a library from another company).
//                 Its method signature is awkward and doesn't match
//                 what our app expects. The Adapter wraps it so our
//                 app never has to deal with the ugly external API directly.
// WITHOUT THIS PATTERN:
//   We'd call thirdPartyApi.doShip(addr + "|" + method + "|" + id)
//   all over our code. If the API changes, we'd update everywhere.
// WITH ADAPTER: We call shippingService.ship(order) cleanly, and the
//               adapter handles the messy conversion internally.
// ============================================================

interface ShippingService {
    void ship(Order order);
}

class ThirdPartyShippingAPI {
    public void doShip(String packedData) {

        String[] parts = packedData.split("\\|\\|");
        System.out.println("[ThirdParty Shipping API] Shipping initiated:");
        System.out.println("  -> Destination : " + parts[0]);
        System.out.println("  -> Method      : " + parts[1]);
        System.out.println("  -> Order Ref   : " + parts[2]);
    }
}
public class Adapter implements ShippingService {

    private ThirdPartyShippingAPI thirdPartyApi;

    public Adapter() {
        this.thirdPartyApi = new ThirdPartyShippingAPI();
    }

    public void ship(Order order) {
        String packedData = order.getShippingAddress()
                + "||" + order.getShippingMethod()
                + "||" + order.getOrderId();

        System.out.println("[Adapter] Adapting order to ThirdParty API format...");
        thirdPartyApi.doShip(packedData);
    }
}
