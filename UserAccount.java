public class UserAccount {
    private String userId = "user123";
    private String pin = "1234";
    private double balance = 10000;

    public String getUserId() {
        return userId;
    }

    public String getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
