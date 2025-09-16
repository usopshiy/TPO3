import {LoginPage} from "../pages/LoginPage";
import {EggsPage} from "../pages/EggsPage";

const loginPage = new LoginPage();
const eggsPage = new EggsPage();

describe('Eggs page tests', () => {
    beforeEach(() => {
        Cypress.on('uncaught:exception', () => { return false });
        cy.allure().epic("E2E Cypress").feature("EggsPage");

        cy.allure().startStep("going to eggs page");
        loginPage.visit();
        loginPage.login();
        eggsPage.visit();
        cy.allure().endStep();
    });

    after( () => {
        cy.visit("/account/exit");
    });

    it("sellEmpty", () => {
        cy.allure().story("trying to sell empty stock");

        cy.allure().startStep("trying to sell");
        eggsPage.sellButton().click();
        cy.allure().endStep();

        cy.allure().startStep("checking for error message");
        eggsPage.checkAlert();
        cy.allure().endStep();
    });
});