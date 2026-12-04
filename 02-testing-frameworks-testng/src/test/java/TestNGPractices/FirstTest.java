package TestNGPractices;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class FirstTest {

    // Look at once ignore , and priority deeply
    @Ignore
    @Test(enabled = true)
    public void sampleLogin() {
        System.out.println("Lets Login !");
    }

    @Test(priority = 1)
    public void username() {
        System.out.println("Your name is :");
    }

    @Test(priority = 1)
    public void password() {
        System.out.println("Your password is :");
    }

    @Test(priority = -1)
    public void findLoginbtn() {
        System.out.println("Login btn find successfully ");
    }

    @BeforeTest()
    public void requiredData() {
        System.out.println("It required username and password");
    }

    @AfterTest
    public void dataClotted() {
        System.out.println("Test successfully Executed");
    }
}
