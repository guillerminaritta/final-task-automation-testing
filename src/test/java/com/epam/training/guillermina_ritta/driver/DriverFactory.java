package com.epam.training.guillermina_ritta.driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.InvalidArgumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * Singleton + ThreadLocal para manejar WebDriver en ejecución paralela.
 */
// Driver responsible for creating, providing, and closing WebDriver instances
public class DriverFactory {
    // Logger used to write information to the console or log files
    private static final Logger log = LoggerFactory.getLogger(DriverFactory.class);
    // Singleton pattern --> ensures there is only one factory instance in the system
    private static final DriverFactory INSTANCE = new DriverFactory();
    // Reinforces that only one instance exists
    private DriverFactory() {
    }

    public static DriverFactory getInstance() {
        return INSTANCE;
    }
    // We create a ThreadLocal so each thread has its own driver → enables parallel execution
    private final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public WebDriver getDriver(String browser) {
        if (driverThreadLocal.get() == null) {
            log.info("Creando WebDriver para navegador: {}", browser);
            WebDriver driver = createDriver(browser);   // Calls a method that creates the driver
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();
            driverThreadLocal.set(driver);  // Associates it with the current thread
        }
        return driverThreadLocal.get();
    }

    private WebDriver createDriver(String browser) {
        if (browser.isEmpty()) throw new InvalidArgumentException("The browser is empty");
        switch (browser) {   // Evaluates which browser to create
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                return new FirefoxDriver(firefoxOptions);
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                return new ChromeDriver(chromeOptions);
            default:
                throw new IllegalArgumentException("Browser " + browser + " is not supported");
        }
    }

    // close the driver
    public void quitDriver() {
        WebDriver driver = driverThreadLocal.get(); // Retrieves the driver associated with the current thread
        if (driver != null) {
            log.info("Cerrando WebDriver");
            driver.quit();
            driverThreadLocal.remove();
        }
    }
}
