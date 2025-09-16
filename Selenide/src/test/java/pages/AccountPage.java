package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$x;

public class AccountPage {
    private final SelenideElement exitButton = $x("/html/body/div/div[2]/aside/div[2]/a[3]");

    @Step("exiting from account")
    public void exit() {
        exitButton.click();
    }

    public boolean checkButton() {
        return exitButton.isDisplayed();
    }
}
