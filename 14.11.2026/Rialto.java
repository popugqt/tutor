import java.util.ArrayList;

public class Rialto extends CryptoWallet {
    private ArrayList<CryptoWallet> wallets = new ArrayList<>();
    private String name;
    private double btcPrice;
    private double commission; // 1% - 1, 1.1% - 1.1
    
    public Rialto(
        String name, 
        String owner, 
        double usdBalance, 
        double btcBalance, 
        double btcPrice, 
        double commission
    ) {
        super(owner, usdBalance, btcBalance);

        this.name = name;
        this.btcPrice = Math.max(0, btcPrice);
        this.commission = Math.max(0, commission);
    }

    public String getName() {
        return name;
    }

    public double getBtcPrice() {
        return btcPrice;
    }

    public void setBtcPrice(double newPrice) {
        btcPrice = Math.max(0, newPrice);
    }

    public double getCommission() {
        return commission;
    }

    public void setCommission(double newCommission) {
        commission = Math.max(0, newCommission);
    }

    public ArrayList<CryptoWallet> getWallets() {
        return wallets;
    }

    public CryptoWallet getWallet(int index) {
        if (index < 0 || index > wallets.size()-1) {
            return null;
        }
        
        return wallets.get(index);
    }

    public boolean addWallet(CryptoWallet wallet) {
        if (wallet == null) {
            return false;
        }

        wallets.add(wallet);
        return true;
    }

    public boolean removeWallet(CryptoWallet wallet) {
        if (wallet == null) {
            return false;
        }

        wallets.remove(wallet);
        return true;
    }

    public boolean buyBtc(CryptoWallet wallet, double amount) {
        double cost = amount * btcPrice;
        cost *= 1+commission/100;
        
        if (
            wallet == null ||
            amount == 0 ||
            cost > wallet.getUsd() ||
            amount > this.getBtc() ||
            !wallet.transfer(this, "usd", cost)
        ) {
            return false;
        }

        if (!super.transfer(wallet, "btc", amount)) {
            super.transfer(wallet, "usd", amount);
            return false;
        }
        return true;
    }
    
    public boolean sellBtc(CryptoWallet wallet, double amount) {
        double cost = amount * btcPrice;
        cost *= 1-commission/100;
        
        if (
            wallet == null ||
            amount == 0 ||
            amount > wallet.getBtc() ||
            cost > this.getUsd() ||
            !wallet.transfer(this, "btc", amount)
        ) {
            return false;
        }

        if (!super.transfer(wallet, "usd", cost)) {
            super.transfer(wallet, "btc", amount);
            return false;
        }
        return true;
    }
    
    public String toString() {
        String borders = "=".repeat(15);
        
        return String.format(
            "%s%n%nName: %s%n" +
            "Owner: %s%n" +
            "USD: %.2f%n" +
            "BTC: %.6f%n" +
            "BTC PRICE: %.2f%n" +
            "Commission: %.2f%s%n%n%s",
            borders,
            name,
            this.getOwner(),
            this.getUsd(),
            this.getBtc(),
            btcPrice,
            commission,
            "%",
            borders
        );
    }
}