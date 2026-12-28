package org.selfpractice.demo.practicestest01.paymentprocessing;

public class CreditCardPayment extends Payment implements Refundable{

    CreditCardPayment(int paymentId, double amount) {
        super(paymentId, amount);
    }

    @Override
    double calculateFee() {
        int fee = getAmount() % 2;
        return fee;
    }

    @Override
    public double refund() {
        return Refundable.super.refund();
    }
}
