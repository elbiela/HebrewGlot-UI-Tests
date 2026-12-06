package ui_tests;

import data_providers.UserDataProvider;
import dto.User;
import manager.AppManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.HomePage;
import pages.LoginPage;
import utils.TestNGListener;

import static utils.PropertiesReader.*;
import static utils.UserFactory.*;

@Listeners(TestNGListener.class)
public class LoginTests extends AppManager {
    LoginPage loginPage;
    User user;
    SoftAssert softAssert;

    @BeforeMethod(alwaysRun = true)
    public void goToLoginPage() {
        logger.info("Start login test");
        new HomePage(getDriver()).clickBtnLogin();
        loginPage = new LoginPage(getDriver());
        softAssert = new SoftAssert();
    }

    @Test(groups = {"smoke", "regress", "user", "positive"})
    public void loginPositiveTest() {
        user = positiveLoginUser();
        loginPage.typeLoginForm(user);
        loginPage.clickBtnLogin();

        Assert.assertTrue(loginPage.isUrlNotContainsText("auth/signin"));
    }

    @Test(groups = {"regress", "user", "negative"})
    public void loginNegativeWrongEmailTest() {
        user = User.builder()
                .email(getProperty("base.properties", "wrongEmail"))
                .password(getProperty("base.properties", "password"))
                .build();
        loginPage.typeLoginForm(user);
        loginPage.clickBtnLogin();

        Assert.assertTrue(loginPage.isTextInAlertPresent("Неверный email или пароль"));
    }

    @Test(groups = {"regress", "user", "negative"})
    public void loginNegativeWrongPasswordTest() {
        user = User.builder()
                .email(getProperty("base.properties", "email"))
                .password(getProperty("base.properties", "wrongPassword"))
                .build();
        loginPage.typeLoginForm(user);
        loginPage.clickBtnLogin();

        Assert.assertTrue(loginPage.isTextInAlertPresent("Неверный email или пароль"));
    }

    @Test(groups = {"regress", "negative"})
    public void loginNegativeEmptyEmailFieldTest() {
        user = positiveLoginUser();
        user.setEmail("");
        loginPage.typeLoginForm(user);
        loginPage.clickBtnLogin();

        Assert.assertTrue(loginPage.isTextInEmailErrorPresent("Проверьте адрес"));
    }

    @Test(groups = {"regress", "negative"})
    public void loginNegativeEmptyPasswordFieldTest() {
        user = positiveLoginUser();
        user.setPassword("");
        loginPage.typeLoginForm(user);
        loginPage.clickBtnLogin();

        Assert.assertTrue(loginPage.isTextInPasswordErrorPresent("Введите пароль"));
    }

    @Test(groups = {"regress", "negative"})
    public void loginNegativeEmptyAllFieldsTest() {
        loginPage.clickBtnLogin();

        softAssert.assertTrue(loginPage.isTextInEmailErrorPresent("Проверьте адрес"),
                "validate email error");
        softAssert.assertTrue(loginPage.isTextInPasswordErrorPresent("Введите пароль"),
                "validate password error");
        softAssert.assertTrue(loginPage.isUrlContainsText("auth/signin"),
                "validate url auth/signin");
        softAssert.assertAll();
    }

    @Test(dataProvider = "dataProviderWrongEmail",
            dataProviderClass = UserDataProvider.class)
    public void loginNegativeWrongEmailFormatTest(User user) {
        loginPage.typeLoginForm(user);
        loginPage.clickBtnLogin();

        Assert.assertTrue(loginPage.isTextInEmailErrorPresent("Проверьте адрес"));
    }
}
