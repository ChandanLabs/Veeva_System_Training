package org.selfpractice.demo.practicestest01.paymentprocessing;

public class UPIPayment extends Payment implements Refundable{
    UPIPayment(int paymentId, double amount) {
        super(paymentId, amount);
    }

    @Override
    double calculateFee() {
        return getAmount();
    }

    @Override
    public double refund() {
        return Refundable.super.refund();
    }
}
