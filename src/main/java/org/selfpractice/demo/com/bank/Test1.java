package org.selfpractice.demo.com.bank;

class Bank {
    int interestRate = 4;

    static void printRules() {
        System.out.println("Bank General Rules");
    }

    void processLoan() {
        System.out.println("Processing Loan in Bank");
    }

}

class SbiBank extends Bank {
    int interestRate = 7;

    static void printRules() {
        System.out.println("SBI Specific Rules");
    }

    @Override
    void processLoan() {
        System.out.println("Processing Loan in SBI");
    }
}

public class Test1 {
    public static void main(String[] args) {
        Bank b = new SbiBank();
        System.out.println(b.interestRate);
        b.printRules();
        b.processLoan();
    }
}