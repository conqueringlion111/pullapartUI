package com.pullapart.test.locators;

import org.openqa.selenium.By;

public class FAQPageLocators {

    public static final By FAQ_DIV_XPATH = By.xpath("//div[contains(text(),'FAQ')]");
    public static final By FAQ_SECTION = By.xpath("//div[contains(@class,'row faq-section')]");
    public static final By SEARCH_FAQS_CSS = By.cssSelector("div.search-input.make-relative");

}
