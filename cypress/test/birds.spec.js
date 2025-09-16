import {LoginPage} from "../pages/LoginPage"
import {BirdsPage} from "../pages/BirdsPage"

const loginPage = new LoginPage();
const birdsPage = new BirdsPage();

describe('Account tests', () => {
    beforeEach(() => {
        Cypress.on('uncaught:exception', () => { return false });
        cy.allure().epic("E2E Cypress").feature("BirdsPage");

        cy.allure().startStep("going to birds page");
        loginPage.visit();
        loginPage.login();
        birdsPage.visit();
        cy.allure().endStep();
    });

    after( () => {
        cy.visit("/account/exit");
    });

    it('buyGreenPoor', () => {
        cy.allure().story("buy green bird with not enough money");

        cy.allure().startStep("trying to buy green bird");
        birdsPage.buyGreenButton().click();
        cy.allure().endStep();

        cy.allure().startStep("checking for error message");
        birdsPage.errorAlert().should('be.visible');
        cy.allure().endStep();
    });

   it('buyYellowPoor', () => {
       cy.allure().story("buy yellow bird with not enough money");

       cy.allure().startStep("trying to buy yellow bird");
       birdsPage.buyYellowButton().click();
       cy.allure().endStep();

       cy.allure().startStep("checking for error message");
       birdsPage.errorAlert().should('be.visible');
       cy.allure().endStep();
   });

    it('buyBrownPoor', () => {
        cy.allure().story("buy brown bird with not enough money");

        cy.allure().startStep("trying to buy brown bird");
        birdsPage.buyBrownButton().click();
        cy.allure().endStep();

        cy.allure().startStep("checking for error message");
        birdsPage.errorAlert().should('be.visible');
        cy.allure().endStep();
    });

    it('buyBluePoor', () => {
        cy.allure().story("buy blue bird with not enough money");

        cy.allure().startStep("trying to buy blue bird");
        birdsPage.buyBlueButton().click();
        cy.allure().endStep();

        cy.allure().startStep("checking for error message");
        birdsPage.errorAlert().should('be.visible');
        cy.allure().endStep();
    });

    it('buyRedPoor', () => {
        cy.allure().story("buy red bird with not enough money");

        cy.allure().startStep("trying to buy red bird");
        birdsPage.buyRedButton().click();
        cy.allure().endStep();

        cy.allure().startStep("checking for error message");
        birdsPage.errorAlert().should('be.visible');
        cy.allure().endStep();
    });

    it('buyKingPoor', () => {
        cy.allure().story("buy King bird with not enough money");

        cy.allure().startStep("trying to buy king bird");
        birdsPage.buyKingBirdButton().click();
        cy.allure().endStep();

        cy.allure().startStep("checking for error message");
        birdsPage.errorAlert().should('be.visible');
        cy.allure().endStep();
    });
});