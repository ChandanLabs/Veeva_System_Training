package org.selfpractice.demo.practices.com.veeva.library.app;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        int loan = 0;
        double fine = 0;

        List<LibraryItems> items = List.of();
        for (LibraryItems item : items) {
            loan = item.getLoanDays();
            fine = item.calculateFine(5);
        }

        System.out.println(loan);
        System.out.println(fine);
    }
}
