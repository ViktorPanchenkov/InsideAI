package Pages;

import org.apache.hc.client5.http.impl.TunnelRefusedException;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.util.List;

public class ListOfAssortmentsPage extends BasePage {

    public ListOfAssortmentsPage(WebDriver webDriver) {
        super(webDriver);
    }


    //There is usual page object, elements on page witch we can use in methods
    By openButtons = By.xpath("//span[text()='Open']/..");
    By deleteButtons = By.xpath("//span[text()='Delete']/..");
    By confirmButton = By.xpath("//span[text()='OK']/..");
    By newAssortmentButton = By.xpath("//div[text()='New Assortment']/..");
    By nameInput = By.id("name");
    By nextButton = By.xpath("//span[text()='Next']/..");
    By assortmentSummaryButton = By.xpath("//span[text()='Summary']/..");
    By searchInput = By.xpath("//input[@type='search']");
    By selectAllButton = By.xpath("//a[text()='Select All']");
    By createButton = By.xpath("//span[text()=' Create ']/..");
    By clearSearchButton = By.xpath("//span[@class='icon is-right is-clickable']");
    By applyButton = By.xpath("//span[text()='Apply']/..");

    By allTab = By.xpath("//a[text()='All']");

    By columnConfigButton = By.xpath("//div[@class='datatable-heading-bar level has-search']/div[2]/div[3]/button");


    public ListOfAssortmentsPage openScenarios(){
        //To find collection of elements we are using $$ if we want to find one element using $
        List<WebElement> listOfOpenButtons = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(openButtons));
        listOfOpenButtons.get(0).click();
        return this;
    }

    public ListOfAssortmentsPage deleteAssortment(){
        List<WebElement> listOfDeleteButtons = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(deleteButtons));
        listOfDeleteButtons.get(0).click();
        return this;
    }

    public ListOfAssortmentsPage clickOnConfirmButton(){
       waitForElementLocatedAndClick(confirmButton);
        return this;
    }
    public ListOfAssortmentsPage clickOnNewAssortmentButton(){
       waitForElementLocatedAndClick(newAssortmentButton);
        return this;
    }
    public ListOfAssortmentsPage enterAssortmentName(String randomName){
      WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
      name.sendKeys(randomName);
        return this;
    }

    public ListOfAssortmentsPage clickOnNextButton() throws InterruptedException {
        Thread.sleep(2000);
        waitForElementLocatedAndClick(nextButton);
        return this;
    }
    public ListOfAssortmentsPage clickOnAssortmentSummaryButton(){

     waitForElementLocatedAndClick(assortmentSummaryButton);
        return this;
    }
    public ListOfAssortmentsPage focusSearchInput(){
       waitForElementLocatedAndClick(searchInput);
        return this;
    }

    public ListOfAssortmentsPage selectItemFromSearchDropdown()  {
        //To find collection of elements we are using $$ if we want to find one element using $
       List<WebElement> listOfSearchItems = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//a[@role='button']/div")));

        listOfSearchItems.get(0).click();
        return this;
    }

    public ListOfAssortmentsPage selectCategory(){
     waitForElementLocatedAndClick(selectAllButton);
        return this;
    }
    public ListOfAssortmentsPage selectOutletClusters(){
        WebElement basicCluster = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='BASIC']")));
        basicCluster.click();
        return this;
    }

    public ListOfAssortmentsPage clickOnCreateButton(){
        waitForElementLocatedAndClick(createButton);
        return this;
    }
    public ListOfAssortmentsPage clickOnClearSearchButton(){
        waitForElementLocatedAndClick(clearSearchButton);
        return this;
    }

    public ListOfAssortmentsPage selectProcessedAssormentInFilters(){
        WebElement statusColumn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Status']")));
        Actions action = new Actions(webDriver);
        action.moveToElement(statusColumn).build().perform();
        List<WebElement> listOfSearchFilters = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//span[@icon-name='icon-search']")));
        listOfSearchFilters.get(2).click();
        List<WebElement> listOfStatuses = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//span[@class='check']")));
        listOfStatuses.get(1).click();
        return this;
    }
    public ListOfAssortmentsPage clickOnApplyButton(){
        waitForElementLocatedAndClick(applyButton);
        return this;
    }

    public ListOfAssortmentsPage switchToAllTab(){
       waitForElementLocatedAndClick(allTab);
        return this;
    }

    public ListOfAssortmentsPage openColumnConfiguration(){
        waitForElementLocatedAndClick(columnConfigButton);
        return this;
    }


    // Next part it boolean methods which should check some condition and return true or fasle
    //Results from boolean methods used in tests.
    // To make checks best way it use Try/Catch construction in java very simple and useful way


    public boolean isScenariosOpened(){
        try{
            // This code waiting for element and if element will not visible test will be failed
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Scenarios']")));

            return true;
        } catch (TimeoutException error){
            Assert.fail("Scenarios was not opened!");
            return false;
        }
    }

    public boolean isAssortmentDeletedTextVisible(){
        // There is we  should check element  displayed or not

        // True will be returned if element displayed and test will be passed
        // If element will not displayed test will be failed
        try {
           WebElement assortmentDeletedMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Assortment successfully deleted']")));
            return true;
        } catch (TimeoutException error){
            Assert.fail("Deleted text is not displayed");
            return false;
        }
    }

    public boolean isAssortmentsSummaryDisplayed(){
        try {
            WebElement setUpText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Assortment Setup']")));
            WebElement clusters = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Product Clusters']")));
            return true;
        } catch (TimeoutException error){
            Assert.fail("Summary is not opened");
            return false;
        }
    }

    public boolean isSearchDataAndSearchResultEqual(){
        String searchData = webDriver.findElement(searchInput).getAttribute("value");
        System.out.println(searchData);
        List<WebElement> searchResults = webDriver.findElements(By.xpath("//tbody/tr[2]/td/a"));
        for( WebElement st: searchResults){
            System.out.println(st.getText());

        }
        // Sometimes to work with collections good idea to use stream api from java like below
        // in this case i have to check every element in collection but i can do it without cycle FOR or While
        if(searchResults.stream().anyMatch(x -> x.getText().equals(searchData))){

            return true;
        } else {Assert.fail(searchData + " is not displayed in the list of search results");
            return false;
        }
    }

    public boolean isNameToShortMessageDisplayed(){
        try {
            WebElement nameToShortText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()=' Name is too short (minimum is 5 characters) ']")));
            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("Error message is not displayed");
            return false;
        }
    }

    public boolean isCategoryIsRequredErrorDisplayed(){
        try {
            WebElement categoryRequredError = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='  At least one category is required ']")));

            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("Category is requred error is not visible!");
            return false;
        }
    }

    public boolean isClusterRequredErrorDisplayed(){
        try {
           WebElement categoryRequredError = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='  At least one cluster is required ']")));
            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("  At least one cluster is required error not visible!");
            return false;
        }
    }

    public boolean isAssortmentHasBeenRunTextDisplayed(){
        try {
            WebElement assortmentRanText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Assortment has been run']")));
            return true;

        } catch (TimeoutException timeoutException){
            Assert.fail(" Assortment has been run text is not displayed!");
            return false;
        }
    }

    public boolean isAllTabSelected(){
        String allTabStyle = webDriver.findElement(allTab).getCssValue("border-bottom-color");
        if (allTabStyle.equals("rgba(122, 208, 255, 1)")){
            System.out.println(allTabStyle);
            return true;
        } else {
            return false;
        }


    }

    public boolean isColumnConfigOpened(){
        try {
            WebElement On_OffText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//th[text()='On / Off']")));
            WebElement columnConfigurationText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Column Configuration']")));
            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("Column configuration not opened");
            return false;
        }
    }


}
