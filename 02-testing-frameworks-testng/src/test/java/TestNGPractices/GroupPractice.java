package TestNGPractices;

import org.testng.annotations.Test;

public class GroupPractice {
    @Test(groups = {"smoke", "regression"})
    public void testValidPassword() {
        System.out.println("This methods comes under group one");
    }

    @Test(groups = "smoke")
    public void testInvalidPassword() {
        System.out.println("This methods comes under group two");
    }
}
