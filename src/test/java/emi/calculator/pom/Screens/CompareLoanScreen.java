package emi.calculator.pom.Screens;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CompareLoanScreen extends BaseScreen {
    public CompareLoanScreen(AndroidDriver driver) {
        super(driver);
    }

    public CompareLoanScreen fillLoan1Amount(int amount) {
        WebElement webElement = getWebElement(By.id("etLoanAmount1"));
        webElement.clear();
        webElement.sendKeys(String.valueOf(amount));
        return this;
    }

    public CompareLoanScreen fillLoan2Amount(int amount) {
        WebElement webElement = getWebElement(By.id("etLoanAmount2"));
        webElement.clear();
        webElement.sendKeys(String.valueOf(amount));
        return this;
    }

    public CompareLoanScreen fillLoan1InterestRate(float interestRate) {
        WebElement webElement = getWebElement(By.id("etInterest1"));
        webElement.clear();
        webElement.sendKeys(String.valueOf(interestRate));
        return this;
    }

    public CompareLoanScreen fillLoan2InterestRate(float interestRate) {
        WebElement webElement = getWebElement(By.id("etInterest2"));
        webElement.clear();
        webElement.sendKeys(String.valueOf(interestRate));
        return this;
    }

    public CompareLoanScreen fillLoan1Months(int months) {
        WebElement webElement = getWebElement(By.id("etPeriod1"));
        webElement.clear();
        webElement.sendKeys(String.valueOf(months));
        return this;
    }

    public CompareLoanScreen fillLoan2Months(int months) {
        WebElement webElement = getWebElement(By.id("etPeriod2"));
        webElement.clear();
        webElement.sendKeys(String.valueOf(months));
        return this;
    }

    public CompareLoanScreen tapCalculateBtn() {
        getWebElement(By.id("btnCalculate")).click();
        return this;
    }

    public CompareLoanScreen tapResetBtn() {
        getWebElement(By.id("btnReset")).click();
        return this;
    }

    public boolean isCompareLoansScreenDisplayed() {
        return !getWebElements(By.id("layoutTable")).isEmpty();
    }
}
