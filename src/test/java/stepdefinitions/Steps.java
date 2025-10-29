package stepdefinitions;

import pages.*;
import utils.ExcelAndExcelComparePayment;

import io.cucumber.java.en.*;

import java.util.Map;

public class Steps {
    PageConstructor pages = new PageConstructor();
    Map<String, String> webData;

    @Given("I am logged into Cyclos website and login with valid credentials")
    public void login() {
        pages.loginPage.login();
        pages.loginPage.loginCredentials();
    }

    @When("I navigate to Contacts and open the specific contact")
    public void openContact() {
        pages.contactPage.contactCredentials();
    }

    @And("I retrieve and store contact details in Excel")
    public void retrieveContactDetailsForExcelAndPayment() {
        webData = pages.contactPage.getContactDetails();
        ExcelAndExcelComparePayment.writeData("ExcelAndExcelComparePayment.xlsx", webData);
    }

    @And("the details should match with manual Excel file for payment {string}")
    public void compareWithExcelAndPayment(String fileName) throws Exception {
        Map<String, String> manualData = ExcelAndExcelComparePayment.readData(fileName);
        boolean match = ExcelAndExcelComparePayment.compare(webData, manualData);
        if (!match) throw new AssertionError("❌ Data mismatch!");
    }

    @Then("I fill the payment details after selecting the contact and see the confirmation and then signout")
    public void makepayment() {
        pages.makePayment.fillPaymentDetails();
    }
}
