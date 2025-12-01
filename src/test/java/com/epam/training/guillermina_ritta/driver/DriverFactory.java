package com.epam.training.guillermina_ritta.driver;

import io.github.bonigarcia.wdm.WebDriverManager;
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
// Driver encargado de crear, entregar y cerrar instancias de WebDriver
public class DriverFactory {
    // logger sirve para escribir informacion en consola o archivos
    private static final Logger log = LoggerFactory.getLogger(DriverFactory.class);
    // patron singleton --> asegura una sola fabrica en el sistema
    private static final DriverFactory INSTANCE = new DriverFactory();
    // refuerza que solo existe una instancia
    private DriverFactory() {
    }

    public static DriverFactory getInstance() {
        return INSTANCE;
    }
    // cramos hilos para que cada hilo tenga su propio driver --> paralelismo
    private final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public WebDriver getDriver(String browser) {
        if (driverThreadLocal.get() == null) {
            log.info("Creando WebDriver para navegador: {}", browser);
            WebDriver driver = createDriver(browser);   // llama a un metodo que crea el driver
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();
            driverThreadLocal.set(driver);  // lo deja asociado al hilo actual
        }
        return driverThreadLocal.get();
    }

    private WebDriver createDriver(String browser) {
        String br = browser == null ? "chrome" : browser.toLowerCase();

        switch (br) {   // evalua que navegador crear
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                return new FirefoxDriver(firefoxOptions);
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                return new ChromeDriver(chromeOptions);
        }
    }

    // cerrar el driver
    public void quitDriver() {
        WebDriver driver = driverThreadLocal.get(); // obtiene el driver asociado al hilo actual
        if (driver != null) {
            log.info("Cerrando WebDriver");
            driver.quit();
            driverThreadLocal.remove();
        }
    }
}
