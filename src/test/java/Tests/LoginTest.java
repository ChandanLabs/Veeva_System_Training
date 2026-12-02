package Tests;
import Pages.LoginPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
    static void main() {
        WebDriver driver = new ChromeDriver();
        LoginPages p = new LoginPages(driver);
        p.display();
        p.print("Chandan");

        p.login("chandan","1234");
        p.login("swamy", "swamy@321");

    }
}
