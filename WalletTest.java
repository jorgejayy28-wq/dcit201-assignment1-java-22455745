// Name: Bawa Damian Ayinbila | Student ID: 22449896 | Question: Q1 (Encapsulation)
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Asare", "0559876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(8000));
        System.out.println("Invalid deposit (0): " + ama.deposit(0));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(500, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(1000, "1234"));
        System.out.println("Transfer to Kojo: " + ama.transfer(kojo, 500, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 100, "1234"));
        System.out.println("Transfer to null wallet: " + ama.transfer(null, 100, "1234"));
        System.out.println("Withdrawal above balance: " + kojo.withdraw(9000, "5678"));
        System.out.println("Withdrawal above daily limit: " + ama.withdraw(5001, "1234"));
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));
        System.out.println("Withdrawal with new PIN: " + ama.withdraw(100, "4321"));

        try {
            new MoMoWallet("Invalid User", "1234567890", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println("\nFinal wallets:");
        System.out.println(ama);
        System.out.println(kojo);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kojo transactions: " + kojo.getTransactionCount());
    }
}
