package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

public class AllocationsPage extends BasePage {

    public AllocationsPage(WebDriver webDriver) {
        super(webDriver);
    }

    By treeMapPage = By.xpath("//a[text()='Tree Map']");
    By outletsPage = By.xpath("//a[text()='Outlets']");

    By closeFullScreenButton = By.xpath("//span[@icon-name='icon-x']");

    By fullScreenButton = By.xpath("//span[@icon-name='icon-maximize']");

    By treeMapSmartFiltersButton = By.xpath("//button[@aria-controls='dropdown-menu2']");

    By applyButton = By.xpath("//span[text()='Apply']/..");

    By treeMapSmartFiltersSearch = By.xpath("//input[@placeholder='Search']");

    By smartTagsButton = By.xpath("//span[@icon-name='svg-icon-tags']/../..");

    By editScenarioButton = By.xpath("//div[text()='Edit']/..");

    By xFasingInput = By.id("multi_edit_facings_0");

    By saveOverridesButton = By.xpath("//div[text()='Save']/..");

    By backButton = By.xpath("//div[text()='Back']/..");

    By optimiseButton = By.xpath("//div[text()='Optimize']/..");

    By addProductsButton = By.xpath("//div[text()='Add Products']/..");

    By addProductsInput = By.xpath("//input[@type='file']");







    public AllocationsPage openThreeMap(){
        waitForElementLocatedAndClick(treeMapPage);
        return this;
    }

    public AllocationsPage openThreeMapInFullScreen(){
        waitForElementLocatedAndClick(fullScreenButton);
        return this;
    }

    public AllocationsPage openSmartFilters(){
    waitForElementLocatedAndClick(treeMapSmartFiltersButton);
    return this;
    }

    public AllocationsPage clickOnSelectAllButton(){
        WebElement selectAllbutton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Select All']")));
        selectAllbutton.click();
        return this;
    }

    public AllocationsPage clickOnApplyButton(){
        waitForElementLocatedAndClick(applyButton);
        return this;
    }

   public AllocationsPage enterValueInSmartFiltersSearch(String value){
        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(treeMapSmartFiltersSearch));
        search.sendKeys(value);
        return this;
    }

    public AllocationsPage openSmartTags(){
        waitForElementLocatedAndClick(smartTagsButton);
        return this;
    }

    public AllocationsPage checkUncheckSmartTag(){
        List<WebElement> listOfSmartTagsChekboxes = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//input[@type='checkbox']")));
        listOfSmartTagsChekboxes.get(1).click();
        return this;
    }

    public AllocationsPage clickOnEditScenariosButton() throws InterruptedException {
       Thread.sleep(1000);
        waitForElementLocatedAndClick(editScenarioButton);
        return this;
    }

    public AllocationsPage enterXfacing(){
        WebElement xFacing = wait.until(ExpectedConditions.visibilityOfElementLocated(xFasingInput));
        xFacing.sendKeys("4");
        return this;
    }

    public AllocationsPage clickOnSaveOverridesButton(){
        waitForElementLocatedAndClick(saveOverridesButton);
        return this;
    }

    public AllocationsPage clickOnBackButton(){
        waitForElementLocatedAndClick(backButton);
        return this;
    }
    public AllocationsPage clickOnOptimiseButton() throws InterruptedException {
        Thread.sleep(1000);
        waitForElementLocatedAndClick(optimiseButton);
        return this;
    }

    public AllocationsPage clickOnAddProductsButton(){
      waitForElementLocatedAndClick(addProductsButton);
      return this;
    }

    public AllocationsPage uploadProductsTemplate(){
        WebElement input = webDriver.findElement(By.xpath("//input[@type='file']"));
        input.sendKeys("C:/Users/USER/Desktop/EmptyTemplate.xlsx");
        Set<String> allWindowHandles = webDriver.getWindowHandles();
        System.out.println(allWindowHandles.size());

        input.click();
        return this;
    }

    public AllocationsPage switchToOutletsTab(){
        waitForElementLocatedAndClick(outletsPage);
        return this;
    }

    public AllocationsPage expandClusterLevel(){
        try {
            WebElement UltraClusters = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='ULTRA']")));
            UltraClusters.click();
        }catch (TimeoutException timeoutException){
            WebElement BasicClusters = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='BASIC']")));
            BasicClusters.click();
        }
        return this;
    }




    // Assertions

    public boolean isTheeMapOpened(){
        try {
            WebElement forcastedUpText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Forecasted Up']")));
            WebElement forcastedDownText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Forecasted Down']")));
            return true;
        }catch (TimeoutException timeoutException){
            Assert.fail("Tree Map is not opened!");
            return false;
        }
    }

    public boolean isThreeMapFullScreenOpened(){
        try {
            WebElement XButton = wait.until(ExpectedConditions.visibilityOfElementLocated(closeFullScreenButton));
            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("Full screen mode is not opened!");
            return false;
        }
    }

    public boolean isSmartFiltersPopUpClosed(){
        try {
            Boolean ApplyInvisible = wait.until(ExpectedConditions.invisibilityOfElementLocated(applyButton));
            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("Smart filters pop up not closed!");
            return false;
        }
    }

    public boolean isNoResultsTextDisplayed(){
        try {
            WebElement noResults = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='No Results']")));
            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("No results text is not visible!");
            return false;
        }
    }

    public boolean isSmartTagsOpened(){
        try {
            WebElement SmartTagsText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Smart Tags']")));
            WebElement resetButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Reset']")));
            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("Smart tags is not opened!");
            return false;
        }
    }

    public boolean isOvveridesSavedMessageDisplayed(){
        try {
            WebElement overridesSavedText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Product overrides have been saved']")));
            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("Ovverides Saved message not displayed!");
            return false;
        }
    }

    public boolean isScenarioOptimazedTextVisible(){
        try {
            WebElement optimazedText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='The scenario is now optimizing']")));
            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("Scenario  optimizing text is not visible!");
            return false;
        }
    }

    public boolean isAddProductPopUpOpened(){
        try {
            WebElement uploadNewProductsText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Upload New Products']")));
            return true;
        }catch (TimeoutException timeoutException){
            Assert.fail("Add product pop up is not opened!");
            return false;
        }
    }

    public boolean isOutletsTabOpened(){
        try {
            WebElement StoreNumberText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Store Number']")));
            return true;
        }catch (TimeoutException timeoutException){
            Assert.fail("Outlets tab is not opened!");
            return false;
        }
    }

    public boolean isClusterLevelsExpanded(){
        try {
            WebElement highCluster = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='HIGH']")));
            WebElement lowCluster = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='LOW']")));
            WebElement mainCluster = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='MAIN']")));
            return true;
        }catch (TimeoutException timeoutException){
            Assert.fail("Cluster levels not expanded!");
            return false;
        }
    }


}
