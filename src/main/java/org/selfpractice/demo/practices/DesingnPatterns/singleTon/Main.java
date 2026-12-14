package org.selfpractice.demo.practices.DesingnPatterns.singleTon;

import javax.swing.plaf.TableHeaderUI;

public class Main {

    static void main() {
        Runnable tasks = () -> {
            Logger.getInstance().log();
        };

        Thread thread1 = new Thread(tasks);
        Thread thread2 = new Thread(tasks);
        Thread thread3 = new Thread(tasks);
        Thread thread4 = new Thread(tasks);
        Thread thread5 = new Thread(tasks);

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();
        thread5.start();


        try {
            thread1.join();
            thread2.join();
            thread3.join();
            thread4.join();
            thread5.join();

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


    }

}
