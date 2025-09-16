export class BirdsPage {

    visit() {
        cy.visit('/account/farm');
    }

    buyGreenButton() {
        return cy.xpath("/html/body/div/div[2]/main/div[2]/form[1]/div[2]/div[4]/button");
    }

    buyYellowButton() {
        return cy.xpath("/html/body/div/div[2]/main/div[2]/form[2]/div[2]/div[4]/button");
    }

    buyBrownButton() {
        return cy.xpath("/html/body/div/div[2]/main/div[2]/form[3]/div[2]/div[4]/button");
    }

    buyBlueButton() {
        return cy.xpath("/html/body/div/div[2]/main/div[2]/form[4]/div[2]/div[4]/button");
    }

    buyRedButton() {
        return cy.xpath("/html/body/div/div[2]/main/div[2]/form[5]/div[2]/div[4]/button");
    }

    buyKingBirdButton() {
        return cy.xpath("/html/body/div/div[2]/main/div[2]/form[6]/div[2]/div[4]/button")
    }

    errorAlert() {
        return cy.xpath("/html/body/div/div[2]/main/div[2]/div")
    }
}