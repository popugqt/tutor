public class Main {
    public static void main(String[] args) {
        Rialto binance = new Rialto(
            "Binance", 
            "Joan",
            139_000_000_000d,
            550_000,
            65_458.92,
            0.1
        );

        CryptoWallet walletOne = new CryptoWallet("Danil", 130_000);
        CryptoWallet walletTwo = new CryptoWallet("Oleg", 5);

        binance.buyBtc(walletOne, 1.2);
        binance.sellBtc(walletOne, 0.2);
        System.out.println(walletOne.toString());   
        walletOne.transfer(walletTwo, "usd", 50_000);
        walletOne.transfer(walletTwo, "btc", 1);
        System.out.println(walletOne.toString());
        System.out.println(walletTwo.toString());
    }
}