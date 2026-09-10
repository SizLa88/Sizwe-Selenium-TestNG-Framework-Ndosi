package Utils;

<<<<<<< HEAD
=======
import org.openqa.selenium.Dimension;
>>>>>>> origin/main
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
<<<<<<< HEAD
import org.openqa.selenium.firefox.FirefoxDriver;

public class BrowserFactory {

    public static WebDriver driver;

    public static WebDriver LaunchBrowser(String browserChoice, String url) {

        if (browserChoice.equalsIgnoreCase("chrome")) {

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");

            driver = new ChromeDriver(options);

        } else if (browserChoice.equalsIgnoreCase("edge")) {

            driver = new EdgeDriver();

        } else {

            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        driver.get(url);

        return driver;
    }

    public static void CloseBrowser() {

        if (driver != null) {

            driver.quit();
            driver = null;
        }
    }
}
=======
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class BrowserFactory {
    static WebDriver driver;

    public static WebDriver launchBrowser(String browserChoice, String url) {
        if (browserChoice.equalsIgnoreCase("ChroMe")) {
            ChromeOptions chromeOptions = new ChromeOptions();
            chromeOptions.addArguments("--headless=new");
            driver = new ChromeDriver(chromeOptions);
        } else if (browserChoice.equalsIgnoreCase("edge")) {
            EdgeOptions edgeOptions = new EdgeOptions();
            edgeOptions.addArguments("--headless=new");
            driver = new EdgeDriver(edgeOptions);
            driver.manage().window().setSize(new Dimension(1920, 1080));
        } else {
            driver = new FirefoxDriver();
        }
        driver.manage().window().maximize();
        driver.get(url);
        driver.manage().window().setSize(new Dimension(1920,1080));
        return driver;
    }
}
>>>>>>> origin/main
