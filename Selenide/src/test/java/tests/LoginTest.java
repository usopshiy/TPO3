package tests;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Allure;
import io.qameta.allure.Story;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.sleep;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {

    @BeforeEach
    public void openLoginPage() {
        loginPage.open();
    }

    @Test
    @Story("Try to login with wrong password")
    @Order(1)
    public void test1EnterWrongPassword() {
        loginPage.login("usopshiy@gmail.com", "aaaaaaaaa");

        assertTrue(loginPage.checkErrorMsg());
    }

    @Test
    @Story("Try to login with not existing account")
    @Order(2)
    public void test2LoginNotExistingAccount() {
        loginPage.login("sometestmail@gmail.com", "aaaaaaaaa");

        Allure.step("checking for redirection to sign-up page");
        assertEquals("https://gold-birds.shop/signup", WebDriverRunner.getWebDriver().getCurrentUrl());
    }

    @Test
    @Story("Try to login with correct credentials")
    @Order(3)
    public void Test3LoginCorrect() {
        loginPage.login("usopshiy@gmail.com", "TestPassword");

        assertEquals("https://gold-birds.shop/account", WebDriverRunner.getWebDriver().getCurrentUrl());
        Selenide.open("https://gold-birds.shop/account/exit");
        sleep(2000);
    }
}
