import java.util.Scanner;

public class Authentication {
    public boolean login(UserAccount account) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter User ID: ");
        String uid = sc.nextLine();

        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        if (uid.equals(account.getUserId()) && pin.equals(account.getPin())) {
            System.out.println("Login Successful ✅");
            return true;
        } else {
            System.out.println("Invalid User ID or PIN ❌");
            return false;
        }
    }
}
