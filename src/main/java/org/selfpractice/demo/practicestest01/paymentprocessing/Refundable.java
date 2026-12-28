package org.selfpractice.demo.practicestest01.paymentprocessing;

public interface Refundable {
    public default double refund() {
        System.out.println("Double refund accepted");
        return 0;
    }

}
