package emi.calculator.pom.Test;

import emi.calculator.pom.Screens.LandingScreen;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LandingTest extends BaseTest {
    LandingScreen landingScreen;
    @Test(priority = 0)
    public void checkCalculatorButtonPresence() {
        landingScreen = screen.goTo(LandingScreen.class);
        Assert.assertTrue(landingScreen.hasEmiCalculatorBtn());
    }

    @Test(priority = 1)
    public void checkCompareLoansButtonPresence() {
        Assert.assertTrue(landingScreen.hasCompareLoansBtn());
    }
}
