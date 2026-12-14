package org.selfpractice.demo.practices.paymentprocessing;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        List<Payment> payments = List.of(new CreditCardPayment(101, 10000),
                                         new UPIPayment(100, 2000),
                                         new WalletPayment(103, 4000));

        for (Payment payment : payments) {
//            if (payment.)
        }

    }
}
