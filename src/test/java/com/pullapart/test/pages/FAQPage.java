package com.pullapart.test.pages;

import com.pullapart.test.locators.FAQPageLocators;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class FAQPage extends PageBase {

    public FAQPage(WebDriver driver) {
        super(driver);
    }


    public FAQPage verifySuccessfulNavigationToFAQPage() {
        wait.waitForVisibility(FAQPageLocators.FAQ_SECTION);
        wait.waitForClickable(FAQPageLocators.FAQ_SECTION);
        boolean navigationSuccess = sel.isPresent(FAQPageLocators.FAQ_DIV_XPATH);
        Assert.assertTrue(navigationSuccess, "navigation to FAQ page not successful");
        return new FAQPage(driver);
    }
}
