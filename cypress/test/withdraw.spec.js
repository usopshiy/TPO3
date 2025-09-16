import {LoginPage} from "../pages/LoginPage";
import {WithdrawPage} from "../pages/WithdrawPage";

const loginPage = new LoginPage();
const withdrawPage = new WithdrawPage();

describe('Withdraw tests', () => {
    beforeEach(() => {
        Cypress.on('uncaught:exception', () => { return false });
        cy.allure().epic("E2E Cypress").feature("WithdrawPage");

        cy.allure().startStep("going to withdraw page");
        loginPage.login();
        withdrawPage.visit();
        cy.allure().endStep();
    });

    after( () => {
        cy.visit("/account/exit");
    });

    it("withdrawLittle", () => {
        cy.allure().story("trying to withdraw too little");

        cy.allure().startStep("entering 999 coins");
        withdrawPage.amountInput().type("999");
        withdrawPage.amountSubmit().click();
        cy.allure().endStep();

        cy.allure().startStep("checking error message");
        withdrawPage.alertHasText("Минимальная сумма для обмена 1000 золотых!");
        cy.allure().endStep();
    })

    it("withdrawPoor", () => {
        cy.allure().story("trying to withdraw amount that we don't have");

        cy.allure().startStep("entering 999999 coins");
        withdrawPage.amountInput().type("999999");
        withdrawPage.amountSubmit().click();
        cy.allure().endStep();

        cy.allure().startStep("checking error message");
        withdrawPage.alertHasText("Недостаточно золотых для обмена!");
        cy.allure().endStep();
    })

    it("withdrawZero", () => {
        cy.allure().story("trying to withdraw zero coins");

        cy.allure().startStep("entering 0 coins");
        withdrawPage.amountInput().type("0");
        withdrawPage.amountSubmit().click();
        cy.allure().endStep();

        cy.allure().startStep("checking error message");
        withdrawPage.alertHasText("Минимальная сумма для обмена 1000 золотых!");
        cy.allure().endStep();
    })

    it("withdrawNegative", () => {
        cy.allure().story("trying to withdraw negative amount");

        cy.allure().startStep("entering -1 coins");
        withdrawPage.amountInput().type("-1");
        withdrawPage.amountSubmit().click();
        cy.allure().endStep();

        cy.allure().startStep("checking error message");
        withdrawPage.alertHasText("Минимальная сумма для обмена 1000 золотых!");
        cy.allure().endStep();
    })

    it("withdrawString", () => {
        cy.allure().story("Checking for type error handling");

        cy.allure().startStep("entering string instead of int");
        withdrawPage.amountInput().type("TestTest");
        withdrawPage.amountSubmit().click();
        cy.allure().endStep();

        cy.allure().startStep("checking error message");
        withdrawPage.alertHasText("Минимальная сумма для обмена 1000 золотых!");
        cy.allure().endStep();
    })
});