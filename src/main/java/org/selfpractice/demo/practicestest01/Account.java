package org.selfpractice.demo.practicestest01;

public class Account {
    private double balance;

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Insufficient Balance!!");
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        try {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
            }
        }
        catch (IllegalArgumentException e){
            e.getMessage();
            e.printStackTrace();
        }
        finally {
            System.out.println("Throw > is a exception handling mechanisum which handles the exeception in the compile time " +
                    "throws is the extended version of throw which catch the exception");
        }
    }
}
