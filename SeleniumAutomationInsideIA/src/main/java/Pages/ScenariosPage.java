package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.util.List;

public class ScenariosPage extends BasePage{

    public ScenariosPage(WebDriver webDriver) {
        super(webDriver);
    }


    By actionButtons = By.xpath("//div[@class='action-buttons']/div/button");
    By renameInput = By.id("input-rename");
    By okButton = By.xpath("//button[text()='Ok']");
    By comparisonButton = By.xpath("//div[text()='Comparison']/..");
    By searchInput = By.xpath("//input[@type='search']");
    By columnConfigurationButton = By.xpath("//div[@class='level-item is-marginless']/button");

    By backButton = By.xpath("//span[@icon-name='icon-arrow-left']/..");


    public ScenariosPage clickOnDuplicateButton(){
        List<WebElement> actionButtonsList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(actionButtons));
        actionButtonsList.get(3).click();
        return this;

    }

    public ScenariosPage enterScenarioName(String scenarioName){
       WebElement rename = wait.until(ExpectedConditions.visibilityOfElementLocated(renameInput));
       rename.clear();
       rename.sendKeys(scenarioName);
        return this;
    }

    public ScenariosPage clickOnOkButton(){
        waitForElementLocatedAndClick(okButton);
        return this;
    }

    public ScenariosPage clickOnRenameButton(){
      List<WebElement> listOfActionButton = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(actionButtons));
      listOfActionButton.get(2).click();
      return this;
    }

    public ScenariosPage clickOnDeleteScenarioButton(){
        List<WebElement> actionButtonsList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(actionButtons));
        actionButtonsList.get(4).click();
        WebElement confirmButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='OK']/..")));
        confirmButton.click();
        return this;
    }

    public ScenariosPage clickOnComparisonButton(){
        waitForElementLocatedAndClick(comparisonButton);
        return this;
    }

    public ScenariosPage focusSearchInput(){
        waitForElementLocatedAndClick(searchInput);
        return this;
    }

    public ScenariosPage selectItemFromDropdown(){
        WebElement optimizedItem = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()=' Optimized ']")));
        optimizedItem.click();
        return this;
    }

    public ScenariosPage clickOnColumnConfigurationButton(){
       waitForElementLocatedAndClick(columnConfigurationButton);

        return this;
    }

    public ScenariosPage clickOnBackButton(){
     waitForElementLocatedAndClick(backButton);
     return this;
    }

    public ScenariosPage clickOnViewAllocationsButton(){
        List<WebElement> actionButtonsList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(actionButtons));
        actionButtonsList.get(0).click();
        return this;
    }






    // Boolean Assertions


    public boolean isScenarioDuplicatedTextDisplayed(){
        try {
            WebElement duplicatedPopUP = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Scenario successfully duplicated']")));

            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("Scenario Duplicated pop up is not displayed");
            return false;
        }
    }
    public boolean isNameToShortMessageDisplayed(){
        try {
          WebElement nameToShortText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()=' Name is too short (minimum is 5 characters) ']")));

            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("Name to short error message is not displayed");
            return false;
        }
    }

    public boolean isScenarioRenamedTextDisplayed(){
        try {
            WebElement scenarioRenamedText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Scenario successfully renamed']")));

            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("Scenario renamed text is not displayed!");
            return false;
        }
    }
    public boolean isComparisonScreenOpened(){
        try {
            WebElement toggleScenarioButton  = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Toggle Scenarios']")));
           WebElement compareScenarioH1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h4[text()='Compare Scenarios']")));

            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("Comparison is not opened!");
            return false;
        }
    }

    public boolean isSearchResultDisplayed(){
        try {
            WebElement searchResult = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()=' Optimized ']")));
            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("Search result is not displayed!");
            return false;
        }
    }
    public boolean isColumnConfigOpened(){
        try {
            WebElement updateButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Update']")));
            WebElement resetButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Reset']")));

            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("Column configuration is not opened!");
            return false;
        }
    }

    public boolean isScenarioDeletedTextDisplayed(){
        try {
           WebElement scenarioDeletedText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Scenario successfully deleted']")));
            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("Scenario deleted text not displayed!");
            return false;
        }
    }


    public boolean isListOfAssortmentsDisplayed(){
        try {
            WebElement newAssortmentButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='New Assortment']/..")));
            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("List of assortments is not opened!");
            return false;
        }
    }

    public boolean isAllocationOpened(){
        try {
            WebElement allocationTab = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Allocation']")));
            WebElement treeMapTab = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Tree Map']")));
            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("Allocations is not opened!");
            return false;
        }
    }



}
