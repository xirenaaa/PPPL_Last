package com.automation.hooks;

import com.automation.context.ScenarioContext;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class CucumberHooks {

    private final ScenarioContext context;

    public CucumberHooks(ScenarioContext context) {
        this.context = context;
    }

    @BeforeAll
    public static void beforeAllScenarios() {
        System.out.println("\n======================================================");
        System.out.println("  Memulai seluruh skenario pengujian login...");
        System.out.println("======================================================\n");
    }

    @AfterAll
    public static void afterAllScenarios() {
        System.out.println("\n======================================================");
        System.out.println("  Seluruh skenario pengujian login telah selesai.");
        System.out.println("======================================================\n");
    }

    @Before(order = 1)
    public void initBrowserBeforeScenario(Scenario scenario) {
        System.out.println("  [BEFORE] Memulai skenario: " + scenario.getName());
        context.initDriver();
    }

    @After(order = 1)
    public void takeScreenshotAndQuitBrowser(Scenario scenario) {
        if (scenario.isFailed()) {
            System.out.println("  [AFTER]  Skenario GAGAL – mengambil screenshot...");
            attachScreenshotToReport(scenario);
        } else {
            System.out.println("  [AFTER]  Skenario LULUS.");
        }
        context.quitDriver();
    }

    private void attachScreenshotToReport(Scenario scenario) {
        try {
            byte[] screenshot = ((TakesScreenshot) context.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Screenshot: " + scenario.getName());
        } catch (Exception e) {
            System.out.println("  [AFTER]  Gagal mengambil screenshot: " + e.getMessage());
        }
    }
}
