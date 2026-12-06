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
import pages.RegistrationPage;
import utils.TestNGListener;

import static utils.UserFactory.*;

@Listeners(TestNGListener.class)
public class RegistrationTests extends AppManager {
    RegistrationPage registrationPage;
    User user;
    SoftAssert softAssert;

    @BeforeMethod(alwaysRun = true)
    public void goToRegistrationPage() {
        logger.info("Start registration test");
        new HomePage(getDriver()).clickBtnLogin();
        new LoginPage(getDriver()).clickBtnRegistration();
        registrationPage = new RegistrationPage(getDriver());
        softAssert = new SoftAssert();
    }

    // осторожно, тут реально создается аккаунт на сайте, не гонять часто
    @Test(groups = {"smoke", "regress", "user", "positive"})
    public void registrationPositiveTest() {
        user = positiveRegistrationUser();
        System.out.println(user);
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickCheckBox();
        registrationPage.clickBtnRegistration();

        Assert.assertTrue(registrationPage.isUrlNotContainsText("auth/signin"));
    }

    @Test(groups = {"regress", "negative"})
    public void registrationNegativeEmptyAllFieldsTest() {
        registrationPage.clickBtnRegistration();

        softAssert.assertTrue(registrationPage.isTextInEmailErrorPresent("Проверьте адрес"),
                "validate email error");
        softAssert.assertTrue(registrationPage.isTextInPasswordErrorPresent("Введите пароль"),
                "validate password error");
        softAssert.assertTrue(registrationPage.isTextInCheckBoxErrorPresent("примите условия"),
                "validate checkbox error");
        softAssert.assertAll();
    }

    @Test(groups = {"regress", "negative"})
    public void registrationNegativeEmptyEmailFieldTest() {
        user = positiveRegistrationUser();
        user.setEmail("");
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickCheckBox();
        registrationPage.clickBtnRegistration();

        Assert.assertTrue(registrationPage.isTextInEmailErrorPresent("Проверьте адрес"));
    }

    @Test(groups = {"regress", "negative"})
    public void registrationNegativeEmptyPasswordFieldTest() {
        user = positiveRegistrationUser();
        user.setPassword("");
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickCheckBox();
        registrationPage.clickBtnRegistration();

        Assert.assertTrue(registrationPage.isTextInPasswordErrorPresent("Введите пароль"));
    }

    @Test(groups = {"regress", "negative"})
    public void registrationNegativeWithoutCheckBoxTest() {
        user = positiveRegistrationUser();
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickBtnRegistration();

        Assert.assertTrue(registrationPage.isTextInCheckBoxErrorPresent("примите условия"));
    }

    @Test(dataProvider = "dataProviderWrongEmail",
            dataProviderClass = UserDataProvider.class)
    public void registrationNegativeWrongEmailFormatTest(User user) {
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickCheckBox();
        registrationPage.clickBtnRegistration();

        Assert.assertTrue(registrationPage.isTextInEmailErrorPresent("Проверьте адрес"));
    }

    @Test(dataProvider = "dataProviderWrongPassword",
            dataProviderClass = UserDataProvider.class)
    public void registrationNegativeShortPasswordTest(User user) {
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickCheckBox();
        registrationPage.clickBtnRegistration();

        Assert.assertTrue(registrationPage.isTextInPasswordErrorPresent("не меньше 6 символов"));
    }

    // проверяю границу: 6 символов уже ок. чекбокс специально не ставлю, иначе форма отправится
    @Test(groups = {"regress", "negative"})
    public void registrationPasswordSixSymbolsTest() {
        user = positiveRegistrationUser();
        user.setPassword("123456");
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickBtnRegistration();

        softAssert.assertTrue(registrationPage.isTextInCheckBoxErrorPresent("примите условия"),
                "validate checkbox error");
        softAssert.assertTrue(registrationPage.isPasswordErrorNotDisplayed(),
                "validate no password error");
        softAssert.assertAll();
    }
}
