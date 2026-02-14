import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserAccount account = new UserAccount();
        Authentication auth = new Authentication();
        TransactionHistory th = new TransactionHistory();
        Operations op = new Operations();

        if (!auth.login(account)) {
            return;
        }

        int choice;
        do {
            System.out.println("\n---- ATM Menu ----");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    th.showHistory();
                    break;
                case 2:
                    op.withdraw(account, th);
                    break;
                case 3:
                    op.deposit(account, th);
                    break;
                case 4:
                    op.transfer(account, th);
                    break;
                case 5:
                    System.out.println("Thank you for using ATM 🙏");
                    break;
                default:
                    System.out.println("Invalid choice ❌");
            }

            System.out.println("Current Balance: " + account.getBalance());

        } while (choice != 5);
    }
}
