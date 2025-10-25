package emi.calculator.pom.Test;

import emi.calculator.pom.Screens.CalculatorScreen;
import emi.calculator.pom.Screens.EmiDetailsScreen;
import emi.calculator.pom.Screens.LandingScreen;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CalculatorTest extends BaseTest {
    private CalculatorScreen calculatorScreen;

    @Test(priority = 0)
    public void calculateLoanAmountSuccessfully() {
        calculatorScreen = screen.goTo(LandingScreen.class)
                .tapOnEmiCalculator()
                .fillAmount(50000)
                .fillInterestRate(7)
                .fillYears(2)
                .fillMonths(5)
                .fillProcessingFees(2)
                .tapCalculateBtn();
        Assert.assertTrue(calculatorScreen.hasEmiDetailsBtn());
        takeScreenshot("CalculateLoanAmountSuccessfully");
    }

    @Test(priority = 1)
    public void resetLoanAmountSuccessfullyV1() {
        calculatorScreen = calculatorScreen
                .tapResetBtn();
        Assert.assertFalse(calculatorScreen.hasEmiDetailsBtn());
        takeScreenshot("ResetLoanAmountSuccessfullyV1");
    }

    @Test(priority = 2)
    public void resetLoanAmountSuccessfullyV2() {
        calculatorScreen = calculatorScreen
                .fillAmount(50000)
                .fillInterestRate(7)
                .fillYears(2)
                .fillMonths(5)
                .fillProcessingFees(2)
                .tapCalculateBtn();
        Assert.assertTrue(calculatorScreen.hasEmiDetailsBtn());
        takeScreenshot("ResetLoanAmountSuccessfullyV2");
    }

    @Test(priority = 3)
    public void checkDetailLoanAmountSuccessfully() {
        EmiDetailsScreen emiDetailsScreen = calculatorScreen
                .fillAmount(50000)
                .fillInterestRate(7)
                .fillYears(2)
                .fillMonths(5)
                .fillProcessingFees(2)
                .tapCalculateBtn()
                .tapViewDetailsBtn();
        takeScreenshot("CheckDetailLoanAmountSuccessfully");
    }
}
