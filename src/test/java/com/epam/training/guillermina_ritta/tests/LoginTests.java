package com.epam.training.guillermina_ritta.tests;

import com.epam.training.guillermina_ritta.base.BaseTest;
import com.epam.training.guillermina_ritta.pages.InventoryPage;
import com.epam.training.guillermina_ritta.pages.LoginPage;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests de login sobre https://www.saucedemo.com/
 */
public class LoginTests extends BaseTest {

    // UC-1: empty credentials
    // DataProvider is used to run the same test with different data sets
    @DataProvider(name = "uc1Data", parallel = true)
    public Object[][] uc1Data() {
        return new Object[][]{
                {"cualquierUsuario", "cualquierPassword",
                        "Epic sadface: Username is required"}
        };
    }
    // This DataProvider feeds the test shouldShowErrorWhenCredentialsAreEmpty

    // UC-2: missing password
    @DataProvider(name = "uc2Data", parallel = true)
    public Object[][] uc2Data() {
        return new Object[][]{
                {"cualquierUsuario", "cualquierPassword",
                        "Epic sadface: Password is required"}
        };
    }
    // This DataProvider feeds the test shouldShowErrorWhenPasswordIsMissing

    // UC-3: valid login — accepted usernames with the same password
    @DataProvider(name = "uc3Users", parallel = true)
    public Object[][] uc3Users() {
        return new Object[][]{
                {"standard_user"},
//                {"locked_out_user"}, --> this user is locked and cannot log in
//                {"problem_user"}, --> this user has problems displaying images correctly
//                {"performance_glitch_user"} --> this user has performance issues
        };
    }
    // This DataProvider feeds the test shouldLoginSuccessfullyWithValidCredentials

    /**
     * UC-1: Login form con username y password vacíos.
     */
    @Test(dataProvider = "uc1Data")
    public void shouldShowErrorWhenCredentialsAreEmpty(String username,
                                                       String password,
                                                       String expectedErrorMessage) throws InterruptedException {
        // We create a LoginPage for the login screen
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();

        // Step 1: type any values
        loginPage.typeUsername(username);
        loginPage.typePassword(password);

        Thread.sleep(1000);

        // Step 2: clear both fields
        loginPage.clearUsername();
        loginPage.clearPassword();
        Thread.sleep(1000);

        // DEBUG: ensure that both fields are actually empty
        // Retrieves what remains in the input and clears it if necessary
        String usernameValue = loginPage.getUsernameValue();
        String passwordValue = loginPage.getPasswordValue();
        log.info("Valor username después de limpiar: '{}'", usernameValue);
        log.info("Valor password después de limpiar: '{}'", passwordValue);

        // If any field is not empty, we clear it again
        if (!usernameValue.isEmpty()) {
            log.warn("Username no está vacío, lo limpio nuevamente");
            loginPage.clearUsername();
        }
        if (!passwordValue.isEmpty()) {
            log.warn("Password no está vacío, lo limpio nuevamente");
            loginPage.clearPassword();
        }

        // Step 3: click the Login button
        loginPage.clickLogin();

        // Step 4: validate that the displayed message matches the expected one
        String actualError = loginPage.getErrorMessage();
        assertThat(actualError)
                .as("Mensaje de error UC-1")
                .isEqualTo(expectedErrorMessage);
    }


    /**
     * UC-2: Login form con username pero password borrada.
     */
    @Test(dataProvider = "uc2Data")
    public void shouldShowErrorWhenPasswordIsMissing(String username,
                                                     String password,
                                                     String expectedErrorMessage) throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();

        // I type username and password, but only clear the password field
        loginPage.typeUsername(username);
        loginPage.typePassword(password);

        Thread.sleep(1000);
        loginPage.clearPassword();
        Thread.sleep(1000);

        loginPage.clickLogin();
        Thread.sleep(1000);

        String actualError = loginPage.getErrorMessage();
        assertThat(actualError)
                .as("Mensaje de error UC-2")
                .isEqualTo(expectedErrorMessage);
    }

    /**
     * UC-3: Login válido con username aceptado y password "secret_sauce".
     */
    @Test(dataProvider = "uc3Users")
    public void shouldLoginSuccessfullyWithValidCredentials(String validUsername) throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();

        loginPage.typeUsername(validUsername);
        loginPage.typePassword("secret_sauce");
        Thread.sleep(1000);
        loginPage.clickLogin();

        Thread.sleep(1000);

        InventoryPage inventoryPage = new InventoryPage(driver);
        String title = inventoryPage.getTitleText();

        assertThat(title)
                .as("Título en dashboard luego de login exitoso")
                .isEqualTo("Swag Labs");
    }
}

