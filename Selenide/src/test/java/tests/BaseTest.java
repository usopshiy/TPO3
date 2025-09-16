package tests;

import com.codeborne.selenide.Configuration;
import configuration.DriverConfig;
import io.qameta.allure.Epic;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import pages.AccountPage;
import pages.LoginPage;
import pages.SignupPage;

@Epic("Selenide")
public abstract class BaseTest {
    protected SignupPage signupPage;
    protected LoginPage loginPage;
    protected AccountPage accountPage;

    @BeforeAll
    public static void beforeAll() {
        DriverConfig.init();
    }

    @BeforeEach
    public void beforeEach() {
        signupPage = new SignupPage();
        loginPage = new LoginPage();
        accountPage = new AccountPage();
    }

}
