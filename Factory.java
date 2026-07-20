// ============================================================
// PATTERN: Factory
// PROBLEM SOLVED: We have 3 payment types (Credit Card, Cash, Wallet).
//                 Without a factory, every place in the code would need
//                 big if-else blocks to decide which payment object to make.
//                 If we add a new payment type later, we'd have to find and
//                 update every single if-else block in the project.
// WITHOUT THIS PATTERN:
//   if (type.equals("credit")) { payment = new CreditCardPayment(); }
//   else if (type.equals("cash")) { payment = new CashPayment(); }
//   ...repeated everywhere in the code
// ============================================================

interface Payment {
    void pay(double amount);
    String getType();
}

class CreditCardPayment implements Payment {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void pay(double amount) {
        String last4 = cardNumber.length() >= 4 ? cardNumber.substring(cardNumber.length() - 4) : cardNumber;
        System.out.println("[Payment] Charged $" + String.format("%.2f", amount)
                + " to Credit Card ending in " + last4);
    }

    public String getType() {
        return "Credit Card";
    }
}

class CashPayment implements Payment {
    public void pay(double amount) {
        System.out.println("[Payment] Cash payment of $" + String.format("%.2f", amount) + " received.");
    }

    public String getType() {
        return "Cash";
    }
}

class WalletPayment implements Payment {
    private String walletId;

    public WalletPayment(String walletId) {
        this.walletId = walletId;
    }

    public void pay(double amount) {
        System.out.println("[Payment] Deducted $" + String.format("%.2f", amount)
                + " from Wallet [" + walletId + "]");
    }

    public String getType() {
        return "Wallet";
    }
}

public class Factory {

    public static Payment createPayment(String type, String detail) {
        if (type.equalsIgnoreCase("credit")) {
            return new CreditCardPayment(detail);
        } else if (type.equalsIgnoreCase("cash")) {
            return new CashPayment();
        } else if (type.equalsIgnoreCase("wallet")) {
            return new WalletPayment(detail);
        } else {
            System.out.println("[Factory] Unknown payment type. Defaulting to Cash.");
            return new CashPayment();
        }
    }
}
