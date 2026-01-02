package Tests;

import DataProviders.ScenariosDataProvider;
import Listeners.RetryTests;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ScenariosTests extends TestBase implements ScenariosDataProvider {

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
                listOfAssortmentsPage.openScenarios();
    }

    @Test(dataProvider = "RandomScenarioNameDataProvider", retryAnalyzer = RetryTests.class)
    public void duplicateScenario(String scenarioName){
        scenariosPage.clickOnDuplicateButton()
                .enterScenarioName(scenarioName)
                .clickOnOkButton();
        Assert.assertTrue(scenariosPage.isScenarioDuplicatedTextDisplayed());
    }
    @Test(retryAnalyzer = RetryTests.class)
    public void duplicateScenarioWithLessThan5symbolsName(){
        scenariosPage.clickOnDuplicateButton()
                .clickOnOkButton();
        Assert.assertTrue(scenariosPage.isNameToShortMessageDisplayed());
    }


    @Test(dataProvider = "RandomScenarioNameDataProvider",retryAnalyzer = RetryTests.class)
    public void renameScenario(String scenarioName){
        scenariosPage.clickOnDuplicateButton()
                .enterScenarioName(scenarioName)
                .clickOnOkButton()
                .clickOnRenameButton()
                .enterScenarioName(scenarioName)
                .clickOnOkButton();

        Assert.assertTrue(scenariosPage.isScenarioRenamedTextDisplayed());
    }

    @Test(dataProvider = "RandomScenarioNameDataProvider", retryAnalyzer = RetryTests.class)
    public void deleteScenario(String scenarioName){
        scenariosPage.clickOnDuplicateButton()
                .enterScenarioName(scenarioName)
                .clickOnOkButton()
                .clickOnDeleteScenarioButton();
        Assert.assertTrue(scenariosPage.isScenarioDeletedTextDisplayed());
    }

    @Test(retryAnalyzer = RetryTests.class)
    public void openComparisonScreen(){
        scenariosPage.clickOnComparisonButton();
        Assert.assertTrue(scenariosPage.isComparisonScreenOpened());
    }

    @Test(retryAnalyzer = RetryTests.class)
    public void searchForScenario(){
        scenariosPage.focusSearchInput()
                .selectItemFromDropdown();
        Assert.assertTrue(scenariosPage.isSearchResultDisplayed());
    }

    @Test(retryAnalyzer = RetryTests.class)
    public void openColumnConfiguration(){
        scenariosPage.clickOnColumnConfigurationButton();
        Assert.assertTrue(scenariosPage.isColumnConfigOpened());
    }

    @Test(retryAnalyzer = RetryTests.class)
    public void returnToListOfAssortmentByBackButton(){
        scenariosPage.clickOnBackButton();
     Assert.assertTrue(scenariosPage.isListOfAssortmentsDisplayed());
    }

    @Test(retryAnalyzer = RetryTests.class)
    public void openAllocations(){
      scenariosPage.clickOnViewAllocationsButton();
      Assert.assertTrue(scenariosPage.isAllocationOpened());
    }




    @AfterMethod
    public void closeWindow(){
        webDriver.quit();
    }
}





