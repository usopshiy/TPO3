import {LoginPage} from "../pages/LoginPage";
import {CreditPage} from "../pages/CreditPage";

const loginPage = new LoginPage();
const creditPage = new CreditPage();

describe('Credit tests', () => {
    beforeEach(() => {
        Cypress.on('uncaught:exception', () => { return false });
        cy.allure().epic("E2E Cypress").feature("CreditPage");

        cy.allure().startStep("going to credit page");
        loginPage.visit();
        loginPage.loginForDebt();
        creditPage.visit();
        cy.allure().endStep();
    });

    after( () => {
        cy.visit("/account/exit");
    });

    it("takeCredit", () => {
        cy.allure().story("taking credit");

        let balance;
        creditPage.balance().invoke("text").then((text) => {
            balance = text;
        })

        cy.allure().startStep("clicking to credit button");
        creditPage.takeCreditButton().click();
        cy.allure().endStep();

        cy.allure().startStep("checking balance");
        creditPage.gotHigher(balance);
        cy.allure().endStep();
    });
});