package tests;

import io.qameta.allure.Story;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SignUpTest extends BaseTest {

    @BeforeEach
    public void goToSignUpPage() {
        signupPage.openSignupPage();
    }

    @Test
    @Story("try to register an existing email")
    public void regExistingUsername() {
        signupPage.signup("usopshiy@gmail.com",
                "asd2222wqsdas",
                "123321",
                "123321",
                true);

        assertTrue(signupPage.checkForEmailError());
    }

    @Test
    @Story("try to register an existing username")
    public void regExistingEmail() {
        signupPage.signup("EduAliy@mail.ru",
                "usopshiy",
                "123321",
                "123321",
                true);

        assertTrue(signupPage.checkForUsernameError());
    }

    @Test
    @Story("try to register with short username")
    public void regShortUsername() {
        signupPage.signup("usopshiy@gmail.com",
                "aa",
                "123321",
                "123321",
                true);

        assertTrue(signupPage.checkForUsernameLengthError());
    }

    @Test
    @Story("try to register with long username")
    public void regLongUsername() {
        signupPage.signup("usopshiy@gmail.com",
                "aaaaaaaaaaaaaaaaaaaaa",
                "123321",
                "123321",
                true);

        assertTrue(signupPage.checkForUsernameLengthError());
    }

    @Test
    @Story("Try to register with short password")
    public void regShortPassword() {
        signupPage.signup("sometestmail@gmail.com",
                "hasdfaqwe",
                "12345",
                "12345",
                true);

        assertTrue(signupPage.checkForPasswordLengthError());
    }
}
