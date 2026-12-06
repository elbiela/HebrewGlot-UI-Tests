package pages;

import dto.User;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        PageFactory.initElements(new AjaxElementLocatorFactory
                (driver, 10), this);
    }

    @FindBy(xpath = "//button[@data-testid='auth-tab-signup']")
    WebElement btnRegistration;

    @FindBy(id = "email")
    WebElement inputEmail;

    @FindBy(id = "password")
    WebElement inputPassword;

    @FindBy(xpath = "//button[@data-testid='auth-submit']")
    WebElement btnLogin;

    @FindBy(id = "email-error")
    WebElement emailError;

    @FindBy(id = "password-error")
    WebElement passwordError;

    @FindBy(xpath = "//main//div[@role='alert']")
    WebElement alertMessage;

    public void typeLoginForm(User user) {
        inputEmail.sendKeys(user.getEmail());
        inputPassword.sendKeys(user.getPassword());
    }

    public void clickBtnLogin() {
        btnLogin.click();
    }

    public void clickBtnRegistration() {
        btnRegistration.click();
    }

    public boolean isTextInEmailErrorPresent(String text) {
        return isTextInElementPresent(emailError, text);
    }

    public boolean isTextInPasswordErrorPresent(String text) {
        return isTextInElementPresent(passwordError, text);
    }

    public boolean isTextInAlertPresent(String text) {
        return isTextInElementPresent(alertMessage, text);
    }
}
