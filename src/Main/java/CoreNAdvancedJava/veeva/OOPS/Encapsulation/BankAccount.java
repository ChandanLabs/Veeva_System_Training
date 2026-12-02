package CoreNAdvancedJava.veeva.OOPS.Encapsulation;

public class BankAccount {
    private double balance;

    public double getBalance() {
        return balance;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
        else{
            System.out.println("Insufficient funds!");
        }
    }
    public void withdraw(double amount) {
        if (amount > 0) {
            balance -= amount;
        }
        else
            System.out.println("Insufficient funds!");
    }
}
