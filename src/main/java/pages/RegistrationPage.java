package pages;

import dto.User;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class RegistrationPage extends BasePage {
    public RegistrationPage(WebDriver driver) {
        PageFactory.initElements(new AjaxElementLocatorFactory
                (driver, 10), this);
    }

    @FindBy(id = "name")
    WebElement inputName;

    @FindBy(id = "email")
    WebElement inputEmail;

    @FindBy(id = "password")
    WebElement inputPassword;

    // у чекбокса id каждый раз разный (_r_1_, _r_r_), поэтому ищу по type
    @FindBy(xpath = "//form//input[@type='checkbox']")
    WebElement checkBox;

    @FindBy(xpath = "//button[@data-testid='auth-submit']")
    WebElement btnRegistration;

    @FindBy(id = "email-error")
    WebElement emailError;

    @FindBy(id = "password-error")
    WebElement passwordError;

    @FindBy(xpath = "//p[contains(@id,'-error') and contains(.,'условия')]")
    WebElement checkBoxError;

    public void typeRegistrationForm(User user) {
        inputName.sendKeys(user.getName());
        inputEmail.sendKeys(user.getEmail());
        inputPassword.sendKeys(user.getPassword());
    }

    public void clickCheckBox() {
        checkBox.click();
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

    public boolean isTextInCheckBoxErrorPresent(String text) {
        return isTextInElementPresent(checkBoxError, text);
    }

    public boolean isPasswordErrorNotDisplayed() {
        return driver.findElements(By.id("password-error")).isEmpty();
    }
}
