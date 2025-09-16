export class EggsPage {

    visit() {
        cy.visit("/account/market");
    }

    sellButton() {
        return cy.xpath("/html/body/div[1]/div[2]/main/div/div[5]/form/button");
    }

    errorAlert() {
        return cy.xpath("/html/body/div[1]/div[2]/main/div/div[2]");
    }

    checkAlert() {
        return this.errorAlert().should('be.visible');
    }
}