package Tests;
import Pages.PerformLoginOnPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PerformTestonLoginPage {
    static void main() {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.get("https://maya.adityauniversity.in/sign-in");

        PerformLoginOnPage page = new PerformLoginOnPage(driver);
        page.PassUserName("23A91A0511");
        page.PassUserPassword("Chandan@123");
        page.PerformUserClick();


        PerformLoginOnPage page2 = new PerformLoginOnPage(driver);
        page2.PassUserName("23A91A0511");
        page2.PassUserPassword("Chandan@321");
        page2.PerformUserClick();

    }
}
