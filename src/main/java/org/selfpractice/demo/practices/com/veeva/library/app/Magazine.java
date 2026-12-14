package org.selfpractice.demo.practices.com.veeva.library.app;

public class Magazine extends LibraryItems{

    @Override
    int getLoanDays() {
        return 7;
    }

    @Override
    double calculateFine(int daysLate) {
        return 1;
    }


}
