package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    // ✅ Updated locators from your provided XPaths
    private By userIdField = By.xpath("//*[@id='formEmail']");
    private By passwordField = By.xpath("//*[@id='formPassword']");
    private By loginButton = By.xpath("//*[@id='root']/div/div/div[2]/div/div/form/button");
    private By passwordEyeIcon = By.xpath("//*[@id='root']/div/div/div[2]/div/div/form/div[2]/img");
    private By errorText = By.xpath("//*[@id='root']/div/div/div[2]/div[1]");  // assuming this is where error appears

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUserId(String userId) {
        driver.findElement(userIdField).clear();
        driver.findElement(userIdField).sendKeys(userId);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public boolean isLoginButtonEnabled() {
        return driver.findElement(loginButton).isEnabled();
    }

    public void togglePasswordVisibility() {
        driver.findElement(passwordEyeIcon).click();
    }

    public boolean isPasswordMasked() {
        String type = driver.findElement(passwordField).getAttribute("type");
        return type.equals("password");
    }

    public String getErrorMessage() {
        return driver.findElement(errorText).getText();
    }
}
