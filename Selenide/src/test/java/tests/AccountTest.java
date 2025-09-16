package tests;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Allure;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.sleep;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class AccountTest extends BaseTest {

    @Test
    @Story("Test exit button")
    public void testAccount() {
        loginPage.open();
        loginPage.login("usopshiy@gmail.com", "TestPassword");

        accountPage.exit();
        sleep(2000);
        Allure.step("checking success of exit");
        assertEquals("https://gold-birds.shop/", WebDriverRunner.getWebDriver().getCurrentUrl());
        assertFalse(accountPage.checkButton());
    }

    @Test
    @Story("Try to login while authorized")
    public void loginAuthorized() {
        loginPage.open();
        loginPage.login("usopshiy@gmail.com", "TestPassword");

        loginPage.open();
        assertEquals("https://gold-birds.shop/account", WebDriverRunner.getWebDriver().getCurrentUrl());
        Selenide.open("https://gold-birds.shop/account/exit");
        sleep(2000);
    }

    @Test
    @Story("Try to signup while authorized")
    public void signupAuthorized() {
        loginPage.open();
        loginPage.login("usopshiy@gmail.com", "TestPassword");

        signupPage.openSignupPage();
        assertEquals("https://gold-birds.shop/account", WebDriverRunner.getWebDriver().getCurrentUrl());
        Selenide.open("https://gold-birds.shop/account/exit");
        sleep(2000);
    }

    @Test
    @Story("Try to access account while unauthorized")
    public void accountAccess() {
        Allure.step("trying to access account page");
        Selenide.open("https://gold-birds.shop/account");
        assertEquals("https://gold-birds.shop/", WebDriverRunner.getWebDriver().getCurrentUrl());
    }
}
