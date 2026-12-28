package org.selfpractice.demo.practicestest01.paymentprocessing;

public class WalletPayment extends Payment{
    WalletPayment(int paymentId, double amount) {
        super(paymentId, amount);
    }

    @Override
    double calculateFee() {
        return getAmount() - 5;
    }
}
