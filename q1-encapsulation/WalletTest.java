// Name: Asiedu Samuel
//  Student ID:22468429
//  Q1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet acc1 = new MoMoWallet("Akosua Mensah", "0245511234", "2468");
        MoMoWallet acc2 = new MoMoWallet("Nana Osei", "0554400987", "1357");

        System.out.println("Deposit 6200: " + acc1.deposit(6200));
        System.out.println("Deposit -20: " + acc1.deposit(-20));
        System.out.println("Wrong PIN withdraw: " + acc1.withdraw(300, "0000"));
        System.out.println("Withdraw 450: " + acc1.withdraw(450, "2468"));
        System.out.println("Transfer 350 to Nana: " + acc1.transfer(acc2, 350, "2468"));
        System.out.println("Withdraw > balance: " + acc1.withdraw(99999, "2468"));
        System.out.println("Exceed daily limit: " + acc1.withdraw(4500, "2468"));
        System.out.println("Change PIN: " + acc1.changePin("2468", "7890"));

        try {
            new MoMoWallet("Bad Phone", "233245511234", "1111");
        } catch (IllegalArgumentException ex) {
            System.out.println("Rejected phone: " + ex.getMessage());
        }

        System.out.println(acc1);
        System.out.println(acc2);
    }
}
