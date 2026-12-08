package com.tests;

import org.testng.annotations.Test;

public class InvocationCountTest {

    // Suppose you want to print a specific test for a number of times then we can use a method called
    // > invocationCount = 10 that will print the test cases for a number of times
    @Test(invocationCount = 10)
    public void sum() {
        int a = 10;
        int b = 20;
        int c = a + b;
        System.out.println(STR."The value of the c: \{c}");
    }

}
