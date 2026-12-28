package org.selfpractice.demo.practicestest01.com.veeva.library.app;

import javax.naming.LimitExceededException;
import java.util.ArrayList;
import java.util.List;

public abstract class LibraryItems {
    private int id;
    private String title;
    private boolean available;

    int getId() {
        return id;
    }
    String getTitle() {
        return title;
    }
    boolean getAvailable() {
        return available;
    }

    abstract int getLoanDays();
    abstract double calculateFine(int daysLate);


    void checkOut() {
        if(isAvailable()) {
        getAvailable();
        System.out.println("Checkout done!");
        }
        else {
            throw new IllegalArgumentException("action is invalid");
        }
    }
    void checkIn() {
        System.out.println("Check is going on!");
    }

    public boolean isAvailable() {
        return available;
    }

    void borrowItem(LibraryItems items) {
        List<LibraryItems> items1 = new ArrayList<>();

        if (items1.stream().count() == 3) {
            try {
                throw new LimitExceededException("Memeber can not access more than 3 ");
            } catch (LimitExceededException e) {
                throw new RuntimeException(e);
            }
        }


    }
}
