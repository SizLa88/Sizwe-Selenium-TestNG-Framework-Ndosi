package Pages;

<<<<<<< HEAD
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver;
=======
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    WebDriver driver;

    @FindBy(xpath = "//span[text()='Login']")
    WebElement loginButton;
>>>>>>> origin/main

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

<<<<<<< HEAD
    private By loginButton =
            By.xpath("//*[@id='app-root']/nav/div[1]/div[3]/button/span[2]");

    private By userProfile =
            By.xpath("//span[contains(text(),'Sizwe')]");

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    public boolean isUserLoggedIn() {
        return driver.findElement(userProfile).isDisplayed();
    }
}
=======
    public void clickLoginButton() {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOf(loginButton));
        loginButton.click();
    }


}
>>>>>>> origin/main
