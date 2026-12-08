package com.tests;

import org.testng.annotations.Test;

public class ExecptionTimeOutTest {

    @Test(invocationTimeOut = 2)
    public void InfiniteLoop() {
        int i = 1; // i++;
        while (i == 1) {
            System.out.println(i); // That's not good at all > Never use such a code base
        }
    }

    // Even though the method is wrong > due to the Exception we are getting the test as a pass
    @Test(expectedExceptions = NumberFormatException.class)
    public void exceptionTest() {
        String str = "1000A";
        Integer.parseInt(str);
    }

}
