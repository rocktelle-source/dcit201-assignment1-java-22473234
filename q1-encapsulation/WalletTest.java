// Name: Chantelle Rockson | Student ID: 22473234 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kwame Boateng", "0559876543", "4321");

        System.out.println("Valid deposit: " + wallet1.deposit(1500.0));
        System.out.println("Invalid deposit (-50): " + wallet1.deposit(-50.0));
        System.out.println("Wrong PIN withdraw: " + wallet1.withdraw(200.0, "0000"));
        System.out.println("Valid withdraw: " + wallet1.withdraw(300.0, "1234"));
        System.out.println("Transfer to wallet2: " + wallet1.transfer(wallet2, 400.0, "1234"));
        System.out.println("Withdraw > balance: " + wallet1.withdraw(5000.0, "1234"));
        System.out.println("Exceed daily limit: " + wallet1.withdraw(4700.0, "1234"));
        System.out.println("Change PIN: " + wallet1.changePin("1234", "9999"));

        try {
            new MoMoWallet("Bad Phone", "1234567890", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        System.out.println(wallet1 + " | tx=" + wallet1.getTransactionCount());
        System.out.println(wallet2 + " | tx=" + wallet2.getTransactionCount());
    }  
} 