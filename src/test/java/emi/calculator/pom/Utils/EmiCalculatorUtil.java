package emi.calculator.pom.Utils;

public class EmiCalculatorUtil {
    public static final int WAIT_TIME = 30;

    public static void waitForDomStable() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
