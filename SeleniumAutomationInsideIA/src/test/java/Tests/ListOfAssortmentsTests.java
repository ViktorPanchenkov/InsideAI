package Tests;

import DataProviders.CreateAssortmentDataProvider;
import Listeners.RetryTests;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ListOfAssortmentsTests extends TestBase implements CreateAssortmentDataProvider {


    @BeforeMethod

    public void login() throws InterruptedException {

        loginPage.clickOnOtherTitleText()
                .enterEmail("viktor@insite.ai")
                .clickOnNextButton()
                .enterPassword("Evgeny123")
                .clickOnNextButton();
        Thread.sleep(7000);
        loginPage.clickOnNextButton()
                .selectInsideRetailerB();
    }



    @Test(retryAnalyzer = RetryTests.class)
    public void deleteAssortment(){
        listOfAssortmentsPage.deleteAssortment()
                .clickOnConfirmButton();
        Assert.assertTrue(listOfAssortmentsPage.isAssortmentDeletedTextVisible());
    }

    @Test(dataProvider = "RandomNameDataProvider1", retryAnalyzer = RetryTests.class)
    public void addNewAssortment(String randomName) throws InterruptedException {
        listOfAssortmentsPage.clickOnNewAssortmentButton()
                .enterAssortmentName(randomName)
                .clickOnNextButton()
                .selectCategory()
                .clickOnNextButton()
                .selectOutletClusters()
                .clickOnNextButton()
                .clickOnNextButton()
                .clickOnNextButton()
                .clickOnCreateButton();

        Assert.assertTrue(listOfAssortmentsPage.isAssortmentHasBeenRunTextDisplayed());
    }

    @Test(dataProvider ="LessThan5SybolsNameDataProvider", retryAnalyzer = RetryTests.class)
    public void addAssortmentWithNameLessThan5Symbols(String shortName) throws InterruptedException {
        listOfAssortmentsPage.clickOnNewAssortmentButton()
                .enterAssortmentName(shortName)
                .clickOnNextButton();
        Assert.assertTrue(listOfAssortmentsPage.isNameToShortMessageDisplayed());
    }
    @Test(dataProvider = "RandomNameDataProvider2", retryAnalyzer = RetryTests.class)
    public void addAssortmentsWithNotSelectedProducts(String randomName) throws InterruptedException {
        listOfAssortmentsPage.clickOnNewAssortmentButton()
                .enterAssortmentName(randomName)
                .clickOnNextButton()
                .clickOnNextButton();

        Assert.assertTrue(listOfAssortmentsPage.isCategoryIsRequredErrorDisplayed());
    }

    @Test(dataProvider = "RandomNameDataProvider3", retryAnalyzer = RetryTests.class)
    public void addAssortmentWithEmptyOutletCluster(String randomName) throws InterruptedException {
        listOfAssortmentsPage.clickOnNewAssortmentButton()
                .enterAssortmentName(randomName)
                .clickOnNextButton()
                .selectCategory()
                .clickOnNextButton()
                .clickOnNextButton();

        Assert.assertTrue(listOfAssortmentsPage.isClusterRequredErrorDisplayed());
    }

    @Test(retryAnalyzer = RetryTests.class)
    public void openAssortmentSummary(){
        listOfAssortmentsPage.clickOnAssortmentSummaryButton();
        Assert.assertTrue(listOfAssortmentsPage.isAssortmentsSummaryDisplayed());
    }
    @Test(retryAnalyzer = RetryTests.class)
    public void searchForAssortment(){
        listOfAssortmentsPage.focusSearchInput()
                .selectItemFromSearchDropdown();

        Assert.assertTrue(listOfAssortmentsPage.isSearchDataAndSearchResultEqual());
    }
    @Test(retryAnalyzer = RetryTests.class)
    public void clearSearch(){
        listOfAssortmentsPage.focusSearchInput()
                .selectItemFromSearchDropdown()
                .clickOnClearSearchButton();
    }
    @Test(retryAnalyzer = RetryTests.class)
    public void viewScenarios(){

        listOfAssortmentsPage.openScenarios();
        Assert.assertTrue(listOfAssortmentsPage.isScenariosOpened());
    }

    @Test(retryAnalyzer = RetryTests.class)
    public void switchToAllTab(){
        listOfAssortmentsPage.switchToAllTab();
        Assert.assertTrue(listOfAssortmentsPage.isAllTabSelected());
    }

    @Test(retryAnalyzer = RetryTests.class)
    public void openColumnConfiguration(){
     listOfAssortmentsPage.openColumnConfiguration();
     Assert.assertTrue(listOfAssortmentsPage.isColumnConfigOpened());

    }


     @AfterMethod
    public void closeWindow(){
        webDriver.quit();
    }
}
