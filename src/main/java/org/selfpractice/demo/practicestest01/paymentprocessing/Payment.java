package org.selfpractice.demo.practicestest01.paymentprocessing;

public abstract class Payment {
    private int paymentId;
    private static double amount;

    Payment(int paymentId, double amount) {
        this.amount = amount;
        this.paymentId = paymentId;
    }

    static int getAmount() {
        if (amount == 0 || amount < 0) {
            throw  new IllegalArgumentException("Invalid amount!");
        }
        return 0;
    }

    abstract double calculateFee();

    public void receipt() {
        System.out.println(paymentId + " " + amount + " ");
    }

    @Override
    public String toString() {
        return "";
    }
}
