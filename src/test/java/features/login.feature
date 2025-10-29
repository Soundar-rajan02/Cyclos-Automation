Feature: Contact Details Validation

  @Excelandexcelcompareandpayment
  Scenario: Verify contact details with manual Excel file
    Given I am logged into Cyclos website and login with valid credentials
    When I navigate to Contacts and open the specific contact
    And I retrieve and store contact details in Excel
    And the details should match with manual Excel file for payment "ExcelAndExcelPaymentManualData.xlsx"
    Then I fill the payment details after selecting the contact and see the confirmation and then signout
