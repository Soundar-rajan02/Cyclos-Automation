package pages;

import utils.SeleniumUtils;

import java.util.HashMap;
import java.util.Map;

public class ContactPage {

    public void contactCredentials() {
        SeleniumUtils.click("//a[@href='/users/contacts']//div");
        SeleniumUtils.click("//a[@href='/ui/users/contacts/7762070814201787455']//avatar");
    }

    public Map<String, String> getContactDetails() {
        Map<String, String> data = new HashMap<>();
        data.put("Name", SeleniumUtils.getText("//label-value[label/span[text()='Name']]/div"));
        data.put("Activation date", SeleniumUtils.getText("//label-value[label/span[text()='Activation date']]/div"));
        data.put("Website", SeleniumUtils.getText("//label-value[label/span[text()='Website']]//a"));
        data.put("Gender", SeleniumUtils.getText("//label-value[label/span[text()='Gender']]/div"));
        data.put("Business type", SeleniumUtils.getText("//label-value[label/span[text()='Business type']]/div"));
        data.put("References", SeleniumUtils.getText("//label-value[label/span[text()='References']]/div"));
        return data;
    }
}
