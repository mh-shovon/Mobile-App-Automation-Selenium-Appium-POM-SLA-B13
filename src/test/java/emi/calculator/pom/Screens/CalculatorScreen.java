package emi.calculator.pom.Screens;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CalculatorScreen extends BaseScreen {
    private final By amountField = (By.id("etLoanAmount"));
    public CalculatorScreen(AndroidDriver driver) {
        super(driver);
    }

    public CalculatorScreen fillAmount(int amount) {
        WebElement element = getWebElement(amountField);
        element.clear();
        element.sendKeys(String.valueOf(amount));
        return this;
    }

    public CalculatorScreen fillInterestRate(float interestRate) {
        WebElement element = getWebElement(By.id("etInterest"));
        element.clear();
        element.sendKeys(String.valueOf(interestRate));
        return this;
    }

    public CalculatorScreen fillYears(int years) {
        WebElement element = getWebElement(By.id("etYears"));
        element.clear();
        element.sendKeys(String.valueOf(years));
        return this;
    }

    public CalculatorScreen fillMonths(int months) {
        WebElement element = getWebElement(By.id("etMonths"));
        element.clear();
        element.sendKeys(String.valueOf(months));
        return this;
    }

    public CalculatorScreen fillProcessingFees(int fees) {
        WebElement element = getWebElement(By.id("etFee"));
        element.clear();
        element.sendKeys(String.valueOf(fees));
        return this;
    }

    public CalculatorScreen tapCalculateBtn() {
        tapElement(By.id("btnCalculate"));
        return this;
    }

    public CalculatorScreen tapResetBtn() {
        tapElement(By.id("btnReset"));
        return this;
    }

    public EmiDetailsScreen tapViewDetailsBtn() {
        tapElement(By.id("btnDetail"));
        return goTo(EmiDetailsScreen.class);
    }

    public boolean hasAmountField() {
        return !getWebElements(amountField).isEmpty();
    }

    public boolean hasEmiDetailsBtn() {
        return !getWebElements(By.id("btnDetail")).isEmpty();
    }
}
