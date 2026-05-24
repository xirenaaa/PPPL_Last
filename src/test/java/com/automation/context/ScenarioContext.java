package com.automation.context;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ScenarioContext {

    private static final int    WAIT_TIMEOUT_SECONDS = 10;
    private static final String LOG_LEVEL_SUPPRESS   = "3";

    private WebDriver     driver;
    private WebDriverWait wait;

    public void initDriver() {
        suppressNoisyLogs();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--log-level=" + LOG_LEVEL_SUPPRESS);

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait   = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT_SECONDS));
    }

    public void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }

    public WebDriver getDriver() {
        return driver;
    }

    public WebDriverWait getWait() {
        return wait;
    }

    private void suppressNoisyLogs() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
    }
}
