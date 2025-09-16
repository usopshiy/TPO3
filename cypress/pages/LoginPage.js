export class LoginPage {

    visit() {
        cy.visit('/login');
    }

    loginInput() {
        return cy.xpath("/html/body/div/div[2]/main/div/div[2]/form/label[1]/input");
    }

    passwordInput() {
        return cy.xpath("/html/body/div/div[2]/main/div/div[2]/form/label[2]/input");
    }

    submitButton() {
        return cy.xpath("/html/body/div/div[2]/main/div/div[2]/form/div/button");
    }

    login() {
        this.visit();
        this.loginInput().type("testtest@gmail.com");
        this.passwordInput().type("123321");
        this.submitButton().click();
    }

    loginForDebt() {
        this.visit();
        this.loginInput().type("usopshiy@gmail.com");
        this.passwordInput().type("TestPassword");
        this.submitButton().click();
    }
}