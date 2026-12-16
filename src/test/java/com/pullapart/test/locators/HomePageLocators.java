package com.pullapart.test.locators;

import org.openqa.selenium.By;

public class HomePageLocators {
    public static final By SELECT_LOCATION_XPATH = By.xpath("//span[@id='select2-location-te-container']");
    public static final By SELECT_LOCATION_CONTAINS_TEXT_XPATH = By.xpath("(//span[@dir='ltr']//ul[contains(@class, 'select2-selection')])[1]");
    public static final By SELECT_LOCATION_INPUT_FIELD_XPATH = By.xpath("//span[@role='combobox']//input[contains(@placeholder,'Search for Location')]");
    public static final By SELECT_MAKE_INPUT_FIELD_XPATH = By.xpath("//input[contains(@placeholder, 'Search for Make')]");
    public static final By SELECT_MODELS_INPUT_FIELD_XPATH = By.xpath("//input[contains(@placeholder, 'Select Model(S)')]");
    public static final By SEARCH_FOR_MODEL_INPUT_FIELD_XPATH = By.xpath("//input[contains(@placeholder, 'Search for Model')]");
//    public static final By SELECT_LOCATION_INPUT_FIELD_CSS = By.cssSelector(".select2-search__field");

    public static By selectInputResult(String location) {
        return By.xpath("//li[contains(text(),'" + location + "')]");
    }
    public static final By SELECT_MAKE_XPATH = By.xpath("//span[contains(text(),'Select Make')]");
    public static final By INPUT_FIELD_CSS = By.cssSelector(".select2-search__field");
    public static final By SELECT_MODEL_XPATH = By.xpath("//span[contains(text(),'Select Model')]");
    public static final By BASIC_SEARCH_BUTTON_XPATH = By.xpath("//div[@class='advanced-search']//button[contains(text(),'Search')]");

    public static final By USED_CARS_LINK_XPATH = By.xpath("//a[@class='nav-link  desktop-only'][contains(text(),'Used Cars')]");
    public static final By FAQ_LINK_XPATH = By.xpath("//a[@class='nav-link desktop-only'][contains(text(),'FAQ')]");

}
