package org.selfpractice.demo.practices.com.veeva.library.app;

public class DVD extends LibraryItems{
    @Override
    int getLoanDays() {
        return 3;
    }

    @Override
    double calculateFine(int daysLate) {
        return 5;
    }
}
