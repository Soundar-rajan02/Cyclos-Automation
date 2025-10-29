package pages;

import utils.SeleniumUtils;

public class MakePayment {

    public void fillPaymentDetails() {
        SeleniumUtils.click("//div[text() = 'Make payment']");
        SeleniumUtils.fill("//input[@type='tel']", config.ConfigReader.get("amount"));
        SeleniumUtils.click("//button[contains(@class, 'btn-primary') and contains(@class, 'align-items-center')]");
        SeleniumUtils.click("//span[text()='Confirm']");
        SeleniumUtils.click("//a[@id='logout-trigger']");
    }
}
