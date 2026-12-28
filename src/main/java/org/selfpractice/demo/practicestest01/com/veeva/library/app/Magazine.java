package org.selfpractice.demo.practicestest01.com.veeva.library.app;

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
