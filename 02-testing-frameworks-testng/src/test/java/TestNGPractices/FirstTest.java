package TestNGPractices;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FirstTest {
    @Test
    public void sampleLogin() {
        System.out.println("Lets Login !");
    }

    @BeforeTest
    public void requiredData() {
        System.out.println("It required username and password");
    }

    @AfterTest
    public void dataClotted() {
        System.out.println("Test successfully Executed");
    }
}
