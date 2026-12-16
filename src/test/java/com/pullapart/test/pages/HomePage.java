package com.pullapart.test.pages;

import com.pullapart.test.locators.HomePageLocators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends PageBase {
    public HomePage(WebDriver driver) {
        super(driver);
    }


    public HomePage clickOnSelectLocation() throws InterruptedException {
        sel.selClickBy(HomePageLocators.SELECT_LOCATION_CONTAINS_TEXT_XPATH);
        return new HomePage(driver);
    }

    public HomePage fillInSearchField(By locator, String search) throws InterruptedException {
        sel.selSendKeysBy(locator, search);
        return new HomePage(driver);
    }

    public HomePage selectSearchResult(String search) throws InterruptedException {
        sel.selClickBy(HomePageLocators.selectInputResult(search));
        Thread.sleep(2500);
        return new HomePage(driver);
    }

    public HomePage clickOnSelectMake() {
        sel.selClickBy(HomePageLocators.SELECT_MAKE_XPATH);
        return new HomePage(driver);
    }

    public HomePage clickOnSelectModel() {
        sel.selClickBy(HomePageLocators.SELECT_MODELS_INPUT_FIELD_XPATH);
        return new HomePage(driver);
    }

    public InventorySearchPage clickOnSearchButton() {
        sel.selClickBy(HomePageLocators.BASIC_SEARCH_BUTTON_XPATH);
        return new InventorySearchPage(driver);
    }

    public FAQPage clickOnFAQLink() {
        sel.selClickBy(HomePageLocators.FAQ_LINK_XPATH);
        return new FAQPage(driver);
    }


}
