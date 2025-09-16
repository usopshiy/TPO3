package pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Condition.*;

public class LoginPage {
    private final String URL = "https://gold-birds.shop/login";

    private final SelenideElement emailInput = $x("/html/body/div/div[2]/main/div/div[2]/form/label[1]/input");
    private final SelenideElement passwordInput = $x("/html/body/div/div[2]/main/div/div[2]/form/label[2]/input");
    private final SelenideElement continueButton = $x("/html/body/div/div[2]/main/div/div[2]/form/div/button");
    private final SelenideElement errorMsg = $x("/html/body/div/div[2]/main/div/p");

    @Step("Filling login form and submitting")
    public void login(String email, String password) {
        emailInput.shouldBe(visible);
        emailInput.setValue(email);
        passwordInput.setValue(password);
        continueButton.click();
    }

    @Step("Opening login page")
    public void open() {
        Selenide.open(URL);
    }

    @Step("Checking for error msg")
    public boolean checkErrorMsg() {
        return errorMsg.isDisplayed();
    }
}
