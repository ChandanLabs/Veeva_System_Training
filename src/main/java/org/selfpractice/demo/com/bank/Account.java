package org.selfpractice.demo.com.bank;

public class Account {

    public String holderName; // public - accessible from everywhere
    double internalAuditScore; //-package-private so that it is accessible inside the com.bank only
    private double balance; // private only accessible inside the account


    public Account(String HolderName, double balance) {
        this.holderName = HolderName;
        this.balance = balance;
    }

//    public Account(String HolderName) {
//        this.holderName = HolderName;
//        this.balance = balance;
//    }

    public void deposit(double amount) {
        this.balance += amount;
        System.out.println("Amount deposited Successfully  :" + amount);
    }

    public void printSummary() {
        System.out.println(holderName+" "+balance);
    }

//    static void main() {
//        Account account = new Account("Praveen",2000);
//    }
}
