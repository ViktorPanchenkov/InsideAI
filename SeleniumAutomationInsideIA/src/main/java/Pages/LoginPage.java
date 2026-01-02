package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver webDriver) {
        super(webDriver);
    }

    By emailInput = By.xpath("//input[@type='email']");
    By nextButton = By.xpath("//input[@type='submit']");
    By passwordInput = By.xpath("//input[@type='password']");


    public LoginPage enterEmail(String email){

        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);

        return this;
    }
    public LoginPage clickOnNextButton(){

        wait.until(ExpectedConditions.visibilityOfElementLocated(nextButton)).click();

        return this;
    }
    public LoginPage enterPassword(String password){

        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).sendKeys(password);

        return this;
    }

    public LoginPage selectWholeFundRetailer(){

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Whole Foods')]"))).click();

        return this;
    }
    public LoginPage selectAcmeCorporationRetailer(){

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'ACME Corporation')]"))).click();
        return this;
    }

    public LoginPage selectInsideRetailerB(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Insite Retailer B')]"))).click();
        return this;

    }

    public LoginPage clickOnOtherTitleText(){

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("otherTileText"))).click();

        } catch (TimeoutException timeoutException){

        }

        return this;
    }


    public boolean isIntelligentAssortmentsScreenOpened(){

        try {
            WebElement intelligentAssortmentsH1Text = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(),'Intelligent Assortment')]")));


            WebElement createdByMeTab1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Created by Me')]")));
            return true;
        } catch (TimeoutException timeoutException){
            Assert.fail("Registration Screen is not opened!");
            return false;
        }
    }
}
