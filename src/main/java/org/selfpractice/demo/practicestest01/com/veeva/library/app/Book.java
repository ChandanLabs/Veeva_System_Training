package org.selfpractice.demo.practicestest01.com.veeva.library.app;

public class Book extends LibraryItems{


    @Override
    int getLoanDays() {
        return 14;
    }

    @Override
    double calculateFine(int daysLate) {
        return 2;
    }


}
