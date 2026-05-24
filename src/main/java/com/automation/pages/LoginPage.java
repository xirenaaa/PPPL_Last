package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public static final String URL = "https://www.saucedemo.com/";

    private static final By INPUT_USERNAME       = By.id("user-name");
    private static final By INPUT_PASSWORD       = By.id("password");
    private static final By BUTTON_LOGIN         = By.id("login-button");
    private static final By LABEL_ERROR          = By.cssSelector("[data-test='error']");
    private static final By LABEL_PRODUCTS_TITLE = By.cssSelector(".title");

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait   = wait;
    }

    public void open() {
        driver.get(URL);
    }

    public void enterUsername(String username) {
        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(INPUT_USERNAME));
        field.clear();
        field.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement field = driver.findElement(INPUT_PASSWORD);
        field.clear();
        field.sendKeys(password);
    }

    public void clickLoginButton() {
        driver.findElement(BUTTON_LOGIN).click();
    }

    public String getErrorMessage() {
        WebElement errorLabel = wait.until(
                ExpectedConditions.visibilityOfElementLocated(LABEL_ERROR));
        return errorLabel.getText();
    }

    public boolean isOnProductsPage() {
        try {
            WebElement title = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(LABEL_PRODUCTS_TITLE));
            return "Products".equalsIgnoreCase(title.getText());
        } catch (Exception e) {
            return false;
        }
    }
}
