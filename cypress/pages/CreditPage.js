export class CreditPage {

    visit() {
        cy.visit("https://gold-birds.shop/account/credit");
    }

    takeCreditButton() {
        return cy.xpath("/html/body/div/div[2]/main/section/div[2]/div/div/div/div[2]/div[4]/button");
    }

    balance() {
        return cy.xpath("/html/body/div/div[2]/aside/div[2]/a[4]/div[2]/strong");
    }

    gotHigher(prev) {
        return this.balance().invoke("text").then((text) => {
            return text > prev;
        });
    }
}