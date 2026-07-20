// ============================================================
// PATTERN: Strategy
// PROBLEM SOLVED: Different customers get different discount rates based
//                 on their loyalty tier. Without strategy, we'd have a
//                 giant if-else chain in one place and adding new tiers
//                 means editing that same messy block every time.
// WITHOUT THIS PATTERN:
//   if (tier.equals("bronze")) discount = 0.05;
//   else if (tier.equals("silver")) discount = 0.10;
//   else if (tier.equals("gold")) discount = 0.20;
//   -- all jumbled in one big method, hard to change or test separately.
// WITH STRATEGY: Each tier is its own small class. Easy to add new tiers.
//
// TIER SYSTEM:
//   No rank  -> 1st order      -> 0% discount
//   Bronze   -> 2nd-4th order  -> 5% discount
//   Silver   -> 5th-9th order  -> 10% discount
//   Gold     -> 10th+ order    -> 20% discount
// ============================================================

interface DiscountStrategy {
    double applyDiscount(double originalPrice);
    String getTierName();
}
class NoDiscount implements DiscountStrategy {
    public double applyDiscount(double originalPrice) {
        return originalPrice; // no change
    }
    public String getTierName() {
        return "None (New Customer)";
    }
}
class BronzeDiscount implements DiscountStrategy {
    public double applyDiscount(double originalPrice) {
        double discount = originalPrice * 0.05;
        System.out.println("[Discount] Bronze tier: 5% off = -$" + String.format("%.2f", discount));
        return originalPrice - discount;
    }
    public String getTierName() {
        return "Bronze (5% off)";
    }
}
class SilverDiscount implements DiscountStrategy {
    public double applyDiscount(double originalPrice) {
        double discount = originalPrice * 0.10;
        System.out.println("[Discount] Silver tier: 10% off = -$" + String.format("%.2f", discount));
        return originalPrice - discount;
    }
    public String getTierName() {
        return "Silver (10% off)";
    }
}
class GoldDiscount implements DiscountStrategy {
    public double applyDiscount(double originalPrice) {
        double discount = originalPrice * 0.20;
        System.out.println("[Discount] Gold tier: 20% off = -$" + String.format("%.2f", discount));
        return originalPrice - discount;
    }
    public String getTierName() {
        return "Gold (20% off)";
    }
}
public class Strategy {
    public static DiscountStrategy getStrategy(int orderCount) {
        if (orderCount <= 1) {
            return new NoDiscount();
        } else if (orderCount <= 4) {
            return new BronzeDiscount();
        } else if (orderCount <= 9) {
            return new SilverDiscount();
        } else {
            return new GoldDiscount();
        }
    }

    public static String getTierName(int orderCount) {
        return getStrategy(orderCount).getTierName();
    }
}
