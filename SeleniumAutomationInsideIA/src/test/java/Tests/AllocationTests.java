package Tests;

import DataProviders.AllocationsDataProvider;
import DataProviders.ScenariosDataProvider;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AllocationTests extends TestBase implements AllocationsDataProvider, ScenariosDataProvider {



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
        scenariosPage.clickOnViewAllocationsButton();
    }

    @Test
    public void openThreeMapTab(){
     allocationsPage.openThreeMap();
        Assert.assertTrue(allocationsPage.isTheeMapOpened());
    }

    @Test
    public void openThreeMapInFullScreen(){
      allocationsPage.openThreeMap()
              .openThreeMapInFullScreen();
      Assert.assertTrue(allocationsPage.isThreeMapFullScreenOpened());
    }

    @Test
    public void useSmartFilters(){
        allocationsPage.openThreeMap()
                .openSmartFilters()
                .clickOnSelectAllButton()
                .clickOnApplyButton();
        Assert.assertTrue(allocationsPage.isSmartFiltersPopUpClosed());

    }

    @Test(dataProvider = "InvalidSearchDataProvider")
    public void searchInSmartFiltersWithInvalidData(String invalidValue){
        allocationsPage.openThreeMap()
                .openSmartFilters()
                .enterValueInSmartFiltersSearch(invalidValue);
        Assert.assertTrue(allocationsPage.isNoResultsTextDisplayed());
    }

    @Test
    public void openSmartTags(){
        allocationsPage.openSmartTags();
        Assert.assertTrue(allocationsPage.isSmartTagsOpened());
    }
    @Test
    public void saveScenarioOverrides() throws InterruptedException {
        allocationsPage.clickOnEditScenariosButton()
                .enterXfacing()
                .clickOnSaveOverridesButton();
        Assert.assertTrue(allocationsPage.isOvveridesSavedMessageDisplayed());
    }

    @Test(dataProvider = "RandomScenarioNameDataProvider")
    public void optimazeScenario(String name) throws InterruptedException {
        allocationsPage.clickOnBackButton();
        scenariosPage.clickOnDuplicateButton()
                .enterScenarioName(name)
                .clickOnOkButton()
                .clickOnViewAllocationsButton();
        allocationsPage.clickOnOptimiseButton();

        Assert.assertTrue(allocationsPage.isScenarioOptimazedTextVisible());

    }

    @Test(dataProvider = "RandomScenarioNameDataProvider1")
    public void openAddProductsPopUp(String name){
        allocationsPage.clickOnBackButton();
        scenariosPage.clickOnDuplicateButton()
                .enterScenarioName(name)
                .clickOnOkButton()
                .clickOnViewAllocationsButton();
        allocationsPage.clickOnAddProductsButton();

        Assert.assertTrue(allocationsPage.isAddProductPopUpOpened());

    }
    @Test
    public void openOutletsTab(){
      allocationsPage.switchToOutletsTab();
      Assert.assertTrue(allocationsPage.isOutletsTabOpened());

    }

    @Test
    public void expandAssortmentLevels(){
       allocationsPage.expandClusterLevel();
       Assert.assertTrue(allocationsPage.isClusterLevelsExpanded());
    }

    @AfterMethod
    public void closeWindow(){
        webDriver.quit();
    }



}
