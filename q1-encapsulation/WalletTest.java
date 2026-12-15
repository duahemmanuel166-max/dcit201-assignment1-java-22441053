// Name: Emmanuel Duah | Student ID: 22441053 | Question: Q1 (Encapsulation Test)

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0209876543", "4321");

        // 1. Valid and invalid deposits
        System.out.println("Valid deposit (6000): " + ama.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + ama.deposit(-50.0));
        System.out.println("Invalid deposit (0): " + ama.deposit(0.0));

        // 2. Withdrawal with wrong PIN
        System.out.println("Withdraw with wrong PIN: " + ama.withdraw(200.0, "9999"));

        // 3. Successful withdrawal
        System.out.println("Valid withdraw (500): " + ama.withdraw(500.0, "1234"));

        // 4. Transfer between wallets
        System.out.println("Transfer 1500 from Ama to Kwame: " + ama.transfer(kwame, 1500.0, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 100.0, "1234"));

        // 5. Withdrawal larger than balance
        System.out.println("Withdraw larger than balance (99999): " + ama.withdraw(99999.0, "1234"));

        // 6. Withdrawal that breaks the daily limit (500 + 1500 = 2000 withdrawn so far; 3500 would reach 5500 > 5000)
        System.out.println("Withdraw breaking daily limit (3500): " + ama.withdraw(3500.0, "1234"));

        // 7. PIN change
        System.out.println("Change PIN (invalid new PIN '12'): " + ama.changePin("1234", "12"));
        System.out.println("Change PIN (wrong old PIN): " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN (valid 1234 -> 5678): " + ama.changePin("1234", "5678"));
        System.out.println("Withdraw with new PIN (200): " + ama.withdraw(200.0, "5678"));

        // 8. Invalid phone number caught
        try {
            new MoMoWallet("Kojo Mensah", "1241234567", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        // 9. Print both wallets at the end
        System.out.println("\nFinal Wallet States:");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kwame + " | Transactions: " + kwame.getTransactionCount());
    }
}