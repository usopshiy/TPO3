package pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Condition.*;

public class SignupPage {
    private final String URL = "https://gold-birds.shop/signup";

    private final SelenideElement emailInput = $x("/html/body/div/div[2]/main/div/form/div/label[1]/input");
    private final SelenideElement nicknameInput = $x("/html/body/div/div[2]/main/div/form/div/label[2]/input");
    private final SelenideElement passwordInput = $x("/html/body/div/div[2]/main/div/form/div/label[3]/input");
    private final SelenideElement repeatPassword = $x("/html/body/div/div[2]/main/div/form/div/label[3]/input");
    private final SelenideElement rulesCheckbox = $x("/html/body/div/div[2]/main/div/form/div/div[1]/label/input");
    private final SelenideElement continueButton = $x("/html/body/div/div[2]/main/div/form/div/div[2]/button");
    private final SelenideElement errorElement = $x("/html/body/div/div[2]/main/div/p");

    @Step("Filling signup form and proceeding")
    public void signup(String email, String nickname, String password, String repeatedPassword, boolean checkbox) {
        emailInput.shouldBe(visible);
        emailInput.setValue(email);
        nicknameInput.setValue(nickname);
        passwordInput.setValue(password);
        repeatPassword.setValue(repeatedPassword);
        if (checkbox) {
            rulesCheckbox.click();
        }
        continueButton.click();
    }

    @Step("Opening signup page")
    public void openSignupPage() {
        Selenide.open(URL);
    }

    @Step("Checking for Email error")
    public boolean checkForEmailError() {
        emailInput.shouldBe(visible);
        return errorElement.isDisplayed() && errorElement.getText().contains("Почта уже зарегистрирована!");
    }

    @Step("Checking for Username is taken error")
    public boolean checkForUsernameError() {
        emailInput.shouldBe(visible);
        return errorElement.isDisplayed() && errorElement.getText().contains("Псевдоним уже зарегистрирован!");
    }

    @Step("Checking for username length error")
    public boolean checkForUsernameLengthError() {
        emailInput.shouldBe(visible);
        return errorElement.isDisplayed() && errorElement.getText().contains("Псевдоним некорректный (3-20 символов)!");
    }

    @Step("Checking for password length error")
    public boolean checkForPasswordLengthError() {
        emailInput.shouldBe(visible);
        return errorElement.isDisplayed() && errorElement.getText().contains("Минимальная длина пароля 6 символов!");
    }
}
