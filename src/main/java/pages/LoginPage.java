package pages;

import utils.SeleniumUtils;

public class LoginPage {

    public void login() {
        SeleniumUtils.navigate("https://demo.cyclos.org/ui/home");
    }

    public void loginCredentials() {
        // same xpaths you used before
        SeleniumUtils.click("//a[@id='login-link']");
        SeleniumUtils.fill("//input[@autocomplete='username']", ConfigReaderProxy.get("username"));
        SeleniumUtils.fill("//input[@autocomplete='password']", ConfigReaderProxy.get("password"));
        SeleniumUtils.click("//button[contains(@class, 'btn-action-primary')]");
    }

    // small proxy to use config reader without importing config everywhere
    static class ConfigReaderProxy {
        static String get(String key) { return config.ConfigReader.get(key); }
    }
}
