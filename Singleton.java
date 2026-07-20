// ============================================================
// PATTERN: Singleton
// PROBLEM SOLVED: We need one shared config object for the whole app
//                 (tax rate, currency, store name). Without this, every
//                 class would create its own config and they could end up
//                 with different values and go out of sync.
// WITHOUT THIS PATTERN: We'd pass a config object into every method,
//                        or use scattered global/static variables.
// ============================================================

public class Singleton {
    private static Singleton instance;
    private double taxRate;
    private String currency;
    private String storeName;
    private Singleton() {
        taxRate = 0.15;
        currency = "PKR(RUPEES)";
        storeName = "Jinbo";
    }
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCurrency() {
        return currency;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public void printSettings() {
        System.out.println("=== " + storeName + " App Settings ===");
        System.out.println("Store Name : " + storeName);
        System.out.println("Tax Rate   : " + (taxRate * 100) + "%");
        System.out.println("Currency   : " + currency);
    }
}
