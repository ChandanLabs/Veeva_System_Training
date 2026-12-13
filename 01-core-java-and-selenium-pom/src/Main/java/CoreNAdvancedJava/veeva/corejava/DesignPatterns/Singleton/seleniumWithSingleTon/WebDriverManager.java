package CoreNAdvancedJava.veeva.corejava.DesignPatterns.Singleton.seleniumWithSingleTon;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverManager {
    private static WebDriverManager instance;
    private static ThreadLocal<WebDriver> threadLocal = new ThreadLocal<>();


    private WebDriverManager() {

    }

    public WebDriverManager getInstance(String browser) {
        if (instance == null) {
            synchronized (WebDriverManager.class) {
                if (instance == null) {
                    instance = new WebDriverManager();
                }
            }
        }
        if (threadLocal.get() == null) {
            instance.initDriver(browser);
        }
        return instance;
    }

    private void initDriver(String browser) {
        switch (browser) {
            case "chrome":
                threadLocal.set(new ChromeDriver());
                break;
            case "firebox":
                threadLocal.set(new FirefoxDriver());
                break;
            default:
                throw new IllegalArgumentException("Unexpected browser: " + browser);
        }
    }


    public WebDriver getDriver() {
        return threadLocal.get();
    }

    public static void quitBrowser() {
        if (threadLocal.get() != null) {
            threadLocal.get().quit();
            threadLocal.remove();
        }
    }

}
