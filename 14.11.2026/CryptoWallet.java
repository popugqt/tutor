public class CryptoWallet {
    private String owner;
    private double usdBalance;
    private double btcBalance;
    
    public CryptoWallet(String owner, double usdBalance) {
        this(owner, usdBalance, 0);
    }

    public CryptoWallet(String owner, double usdBalance, double btcBalance) {
        this.owner = owner;
        this.usdBalance = Math.max(0, usdBalance);
        this.btcBalance = Math.max(0, btcBalance);
    }

    public String getOwner() {
        return owner;
    }

    public double getUsd() {
        return usdBalance;
    }

    public double getBtc() {
        return btcBalance;
    }

    public boolean transfer(CryptoWallet receiver, String valuta, double amount) {
        if (receiver == null || !receiver.receive(this, valuta, amount)) return false;
        
        switch (valuta) {
            case "usd" -> usdBalance -= amount;
            case "btc" -> btcBalance -= amount;
            default -> {return false;}
        }
        return true;
    }

    public boolean receive(CryptoWallet sender, String valuta, double amount) {
        if (sender == null || amount == 0) return false;

        switch (valuta) {
            case "usd" -> {
                if (amount > sender.getUsd()) return false;

                usdBalance += amount;
            }
            case "btc" -> {
                if (amount > sender.getBtc()) return false;

                btcBalance += amount;
            }
            default -> {return false;}
        }
        return true;
    }

    public String toString() {
        String borders = "=".repeat(15);
        
        return String.format(
            "%s%n%nOwner: %s%n" +
            "USD: %.2f%n" +
            "BTC: %.6f%n%n%s",
            borders,
            owner,
            usdBalance,
            btcBalance,
            borders
        );
    }
}