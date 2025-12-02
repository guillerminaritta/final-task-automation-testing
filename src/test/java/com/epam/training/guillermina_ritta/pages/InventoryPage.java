package com.epam.training.guillermina_ritta.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Página luego del login exitoso (dashboard).
 */
// We use the Page Object Model (POM) pattern
public class InventoryPage {

    private static final Logger log = LoggerFactory.getLogger(InventoryPage.class);
    // WebDriver coming from the test
    private final WebDriver driver;

    // Logo containing the text "Swag Labs"
    private final By appLogo = By.cssSelector("div.app_logo");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitleText() {
        String text = driver.findElement(appLogo).getText();
        log.info("Texto del título en InventoryPage: {}", text);
        return text;
    }
}
