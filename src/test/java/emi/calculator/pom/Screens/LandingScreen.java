package emi.calculator.pom.Screens;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class LandingScreen extends BaseScreen {
    private final By emiCalculatorBtn = By.id("btnStart");
    private final By compareLoansBtn = By.id("btnCompare");

    public LandingScreen(AndroidDriver driver) {
        super(driver);
    }

    public CalculatorScreen tapOnEmiCalculator() {
        tapElement(emiCalculatorBtn);
        return goTo(CalculatorScreen.class);
    }

    public CompareLoanScreen tapOnCompareLoans() {
        tapElement(compareLoansBtn);
        return goTo(CompareLoanScreen.class);
    }

    public boolean hasEmiCalculatorBtn() {
        return getWebElements(emiCalculatorBtn).size() > 0;
    }

    public boolean hasCompareLoansBtn() {
        return getWebElements(compareLoansBtn).size() > 0;
    }
}
