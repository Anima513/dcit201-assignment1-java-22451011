// Name: Sarpong Ernestina
// Student ID: 22451011
// Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(10000));
        System.out.println("Invalid deposit: " + ama.deposit(-50));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(100, "0000"));
        System.out.println("Good withdrawal: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("More than balance: " + kofi.withdraw(1000, "5678"));
        System.out.println("Over daily limit: " + ama.withdraw(4500, "1234"));
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 10, "4321"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "4321"));

        try {
            new MoMoWallet("Bad Number", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kofi);
    }
}
