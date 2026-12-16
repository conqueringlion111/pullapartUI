package com.pullapart.test;

import com.pullapart.test.locators.HomePageLocators;
import org.testng.annotations.Test;

public class BasicSearch extends TestBase {

    @Test(groups = {"basicsearch"}, description = "test to perform basic search")
    public void performBasicSearchInGeorgia() throws InterruptedException {
        String location = "Atlanta North";
        String make = "INFINITI";
        String model = "Q45";
        homepage.clickOnSelectLocation()
                .fillInSearchField(HomePageLocators.SELECT_LOCATION_INPUT_FIELD_XPATH, location)
                .selectSearchResult(location)
                .clickOnSelectMake()
                .fillInSearchField(HomePageLocators.SELECT_MAKE_INPUT_FIELD_XPATH, make)
                .selectSearchResult(make)
                .clickOnSelectModel()
                .fillInSearchField(HomePageLocators.SEARCH_FOR_MODEL_INPUT_FIELD_XPATH, model)
                .selectSearchResult(model)
                .clickOnSearchButton()
                .verifySearchSuccessful(make, model);
    }

    @Test(groups = {"basicsearch"}, dataProvider = "dataProvider", description = "test to show test data being passed " +
            "in via testNG data provider")
    public void performBasicSearchInGeorgiaWithDataProvider(String location, String make, String model) throws InterruptedException {
        homepage.clickOnSelectLocation()
                .fillInSearchField(HomePageLocators.SELECT_LOCATION_INPUT_FIELD_XPATH, location)
                .selectSearchResult(location)
                .clickOnSelectMake()
                .fillInSearchField(HomePageLocators.SELECT_MAKE_INPUT_FIELD_XPATH, make)
                .selectSearchResult(make)
                .clickOnSelectModel()
                .fillInSearchField(HomePageLocators.SEARCH_FOR_MODEL_INPUT_FIELD_XPATH, model)
                .selectSearchResult(model)
                .clickOnSearchButton()
                .verifySearchSuccessful(make, model);
    }
}
