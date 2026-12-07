package TestNGPractices;

import org.testng.annotations.Test;

public class GroupPractice {

    @Test(groups = {"smoke"})
    public void testValidPassword() {
        System.out.println("This methods comes under smoke group");
    }

    @Test(groups = {"regression"})
    public void testInvalidPassword() {
        System.out.println("This methods comes under regression group");
    }

    @Test(groups = {"sanity", "regression"})
    public void validLogin() {
        System.out.println("This methods comes under sanity and regression group");
    }

    @Test(groups = {"smoke", "regression"})
    public void invalidLogin() {
        System.out.println("This methods comes under smoke and regression group");
    }
}
