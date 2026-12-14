package org.selfpractice.demo.practices.paymentprocessing;

public class WalletPayment extends Payment{
    WalletPayment(int paymentId, double amount) {
        super(paymentId, amount);
    }

    @Override
    double calculateFee() {
        return getAmount() - 5;
    }
}
