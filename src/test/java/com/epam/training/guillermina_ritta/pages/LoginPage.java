package com.epam.training.guillermina_ritta.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Page Object para la página de login de https://www.saucedemo.com/
 */
public class LoginPage {
    // We create the logger to write information to the console
    private static final Logger log = LoggerFactory.getLogger(LoginPage.class);
    // We centralize the page URL so we don't have to write it in every test
    private static final String PAGE_URL = "https://www.saucedemo.com/";
    // Driver used by BaseTest
    private final WebDriver driver;

    // Locators using CSS --> used to find elements on the page
    private final By usernameInput = By.cssSelector("input[data-test='username']");
    private final By passwordInput = By.cssSelector("input[data-test='password']");
    private final By loginButton = By.cssSelector("input[data-test='login-button']");
    private final By errorMessage = By.cssSelector("h3[data-test='error']");
    // Receives the driver from the test
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        log.info("Abriendo página: {}", PAGE_URL);
        driver.get(PAGE_URL);
    }

    public void typeUsername(String username) {
        log.info("Escribiendo username: {}", username);
        driver.findElement(usernameInput).sendKeys(username);
    }

    public void typePassword(String password) {
        log.info("Escribiendo password: {}", password);
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clearUsername() {
        log.info("Limpiando campo username");
        WebElement element = driver.findElement(usernameInput);
        element.click();
        element.sendKeys(Keys.chord(Keys.CONTROL, "a"));  // selecciona todo
        element.sendKeys(Keys.DELETE);                    // elimina
    }

    public void clearPassword() {
        log.info("Limpiando campo password");
        WebElement element = driver.findElement(passwordInput);
        element.click();
        element.sendKeys(Keys.chord(Keys.CONTROL, "a"));  // selecciona todo
        element.sendKeys(Keys.DELETE);                    // elimina
    }


    public void clickLogin() {
        log.info("Click en botón Login");
        driver.findElement(loginButton).click();
    }

    public String getErrorMessage() {
        String text = driver.findElement(errorMessage).getText();
        log.info("Mensaje de error mostrado: {}", text);
        return text;
    }

    public String getUsernameValue() {
        return driver.findElement(usernameInput).getAttribute("value");
    }

    public String getPasswordValue() {
        return driver.findElement(passwordInput).getAttribute("value");
    }
}

