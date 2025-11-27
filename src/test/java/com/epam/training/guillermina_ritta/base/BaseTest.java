package com.epam.training.guillermina_ritta.base;

import com.epam.training.guillermina_ritta.driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

/**
 * Clase base para todos los tests.
 */
public abstract class BaseTest {

    protected WebDriver driver;
    protected final Logger log = LoggerFactory.getLogger(getClass());


    @Parameters("browser")
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional("chrome") String browser) {
        log.info("Iniciando test con navegador: {}", browser);
        driver = DriverFactory.getInstance().getDriver(browser);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        log.info("Finalizando test");
        DriverFactory.getInstance().quitDriver();
    }
}

