public class walletTest {
    public static void main(String[] args) {

        MoMoWallet wallet1 = new MoMoWallet("Ama", "0541234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kofi", "0549876543", "5678");

        // Deposit tests
        System.out.println(wallet1.deposit(1000));
        System.out.println(wallet2.deposit(-1500));
        System.out.println();

        // Withdrawal tests
        System.out.println(wallet1.withdraw(300, "1634"));
        System.out.println(wallet1.withdraw(400, "1234"));
        System.out.println();

        // Transfer tests
        System.out.println(wallet1.transfer(wallet2, 200, "1234"));
        System.out.println(wallet2.transfer(wallet1, 200, "5678"));
        System.out.println();

        // Withdrawal exceeding balance
        System.out.println(wallet1.withdraw(700, "1234"));

        // Test daily withdrawal limit
    System.out.println("Daily limit test:");
    System.out.println(wallet1.withdraw(5000, "1234"));

    // Test PIN change
    System.out.println("PIN change test:");
    System.out.println(wallet1.changePin("1234", "4321"));
    System.out.println(wallet1.withdraw(100, "1234"));
    System.out.println(wallet1.withdraw(100, "4321"));

    // Test invalid phone number
    System.out.println("Invalid phone number test:");

    try {
    MoMoWallet wallet3 = new MoMoWallet("John", "12345", "1234");
    } catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
    }

    // Display final wallet details
    System.out.println("Final wallet details:");
    System.out.println(wallet1);
    System.out.println(wallet2);

    System.out.println("Ama's transaction count: " + wallet1.getTransactionCount());
    System.out.println("Kofi's transaction count: " + wallet2.getTransactionCount());

    System.out.println(wallet1.transfer(wallet1, 100, "4321"));
    System.out.println(wallet1.transfer(null, 100, "4321"));

    // Daily withdrawal limit test
MoMoWallet wallet3 = new MoMoWallet("John", "0241234567", "1111");
System.out.println("Daily limit test:");
System.out.println(wallet3.deposit(6000));
System.out.println(wallet3.withdraw(4000, "1111"));
System.out.println(wallet3.withdraw(1500, "1111"));
System.out.println(wallet3);
    }
}