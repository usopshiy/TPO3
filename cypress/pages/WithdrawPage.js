export class WithdrawPage {

    visit() {
        cy.visit("/account/swap");
    }

    amountInput() {
        return cy.xpath("/html/body/div/div[2]/main/section/div[2]/form/label/input");
    }

    amountSubmit() {
        return cy.xpath("/html/body/div/div[2]/main/section/div[2]/form/div/button");
    }

    errorAlert() {
        return cy.xpath("/html/body/div/div[2]/main/section/div[2]/div");
    }

    alertHasText(text) {
        return this.errorAlert().contains(text).should('be.visible');
    }
}