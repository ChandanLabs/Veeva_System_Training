package org.selfpractice.demo.com.app;

import org.selfpractice.demo.com.bank.Account;
public class Main {
    static void main() {

        Account account = new Account("Chandan", 2000);
        account.deposit(20001);
        account.printSummary();
        account.printSummary();
    }
}
