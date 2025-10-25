package emi.calculator.pom.Test;

import emi.calculator.pom.Screens.CompareLoanScreen;
import emi.calculator.pom.Screens.LandingScreen;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CompareLoansTest extends BaseTest {
    private CompareLoanScreen compareLoanScreen;

    @Test(priority = 0)
    public void checkCompareLoansShouldSucceed() {
        compareLoanScreen = screen.goTo(LandingScreen.class)
                .tapOnCompareLoans()
                .fillLoan1Amount(1000000)
                .fillLoan1InterestRate(10)
                .fillLoan1Months(24)
                .fillLoan2Amount(500000)
                .fillLoan2InterestRate(9)
                .fillLoan2Months(12)
                .tapCalculateBtn();
        Assert.assertTrue(compareLoanScreen.isCompareLoansScreenDisplayed());
    }

    @Test(priority = 1)
    public void resetCompareLoansShouldSucceedV1() {
        compareLoanScreen = compareLoanScreen
                .tapResetBtn();
        Assert.assertFalse(compareLoanScreen.isCompareLoansScreenDisplayed());
    }

    @Test(priority = 2)
    public void resetCompareLoansShouldSucceedV2() {
        compareLoanScreen = compareLoanScreen
                .fillLoan1Amount(1000000)
                .fillLoan1InterestRate(10)
                .fillLoan1Months(24)
                .fillLoan2Amount(500000)
                .fillLoan2InterestRate(9)
                .fillLoan2Months(12)
                .tapCalculateBtn()
                .tapResetBtn();
        Assert.assertFalse(compareLoanScreen.isCompareLoansScreenDisplayed());
    }
}
