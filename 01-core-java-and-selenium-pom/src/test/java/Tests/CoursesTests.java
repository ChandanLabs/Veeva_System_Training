package Tests;
import Pages.Courses;
import Pages.PerformLoginOnPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CoursesTests {
    static void main() {
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

        driver.get("https://maya.adityauniversity.in/sign-in");

        PerformLoginOnPage pages = new PerformLoginOnPage(driver);
        pages.PassUserName("");

        Courses course = new Courses(driver);
        course.goTo_Courses();
        course.goTo_OwlCode();

    }
}
