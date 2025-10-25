package emi.calculator.pom.Screens;

import com.aventstack.extentreports.Status;
import emi.calculator.pom.Report.ReportTestManager;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class BaseScreen extends Screen {
    public BaseScreen(AndroidDriver driver) {
        super(driver);
    }

    @Override
    public WebElement getWebElement(By selector) {
        try {
            addInfo("Selenium Webdriver going to find a WebElement with " + selector + " Locator");
            return driver.findElement(selector);
        } catch (NoSuchElementException e) {
            addFailInfo("Selenium Webdriver is not found a Web Element with " + selector + " Locator");
            System.err.println("Element not found: " + selector);
        } catch (Exception e) {
            addFailInfo("Unexpected error in getWebElement with " + selector + " Locator: " + e.getMessage());
            System.err.println("Unexpected error in getWebElement: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<WebElement> getWebElements(By selector) {
        try {
            addInfo("Selenium Webdriver going to find a WebElement with " + selector + " Locator");
            return driver.findElements(selector);
        } catch (NegativeArraySizeException e) {
            addFailInfo("Selenium Webdriver is not found a Web Element with " + selector + " Locator");
            System.err.println("Elements not found: " + selector);
        } catch (Exception e) {
            addFailInfo("Unexpected error in getWebElement with " + selector + " Locator: " + e.getMessage());
            System.out.println("Unexpected error in getWebElements: " + e.getMessage());
        }
        return null;
    }

    @Override
    public String getText(By selector) {
        return getWebElement(selector).getText().trim();
    }

    @Override
    public void tapElement(By selector) {
        try {
            addInfo("Selenium Webdriver going to find a WebElement with " + selector + " Locator");
            wait.until(ExpectedConditions.elementToBeClickable(getWebElement(selector))).click();
        } catch (NoSuchElementException e) {
            addFailInfo("Selenium Webdriver is not found a Web Element with " + selector + " Locator");
            System.err.println("Element not clickable: " + selector);
        } catch (Exception e) {
            addFailInfo("Unexpected error in getWebElement with " + selector + " Locator: " + e.getMessage());
            System.err.println("Unexpected error during clicking: " + e.getMessage());
        }
    }

    @Override
    public void setWait(By selector) {
        try {
            addInfo("Selenium Webdriver going to find a WebElement with " + selector + " Locator");
            wait.until(ExpectedConditions.visibilityOf(getWebElement(selector)));
        } catch (NoSuchElementException e) {
            addFailInfo("Selenium Webdriver is not found a Web Element with " + selector + " Locator");
            System.err.println("Element not clickable: " + selector);
        } catch (Exception e) {
            addFailInfo("Unexpected error in getWebElement with " + selector + " Locator: " + e.getMessage());
            System.err.println("Unexpected error during Wait: " + e.getMessage());
        }
    }

    @Override
    public int getWebElementSize(By selector) {
        return getWebElements(selector).size();
    }

    public void addFailInfo(String message) {
        if (ReportTestManager.getTest() != null) {
            ReportTestManager.getTest().log(Status.FAIL, message);
        }
    }

    public void addInfo(String message) {
        if (ReportTestManager.getTest() != null) {
            ReportTestManager.getTest().log(Status.INFO, message);
        }
    }
}
