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

    // UC-1: credenciales vacías
    // DataProvider sirve para ejecutar el mismo test con distintos datos
    @DataProvider(name = "uc1Data", parallel = true)
    public Object[][] uc1Data() {
        return new Object[][]{
                {"cualquierUsuario", "cualquierPassword",
                        "Epic sadface: Username is required"}
        };
    }
    // este DataProvider alimenta a el test shouldShowErrorWhenCredentialsAreEmpty

    // UC-2: falta password
    @DataProvider(name = "uc2Data", parallel = true)
    public Object[][] uc2Data() {
        return new Object[][]{
                {"cualquierUsuario", "cualquierPassword",
                        "Epic sadface: Password is required"}
        };
    }
    // este DataProvider alimenta a el test shouldShowErrorWhenPasswordIsMissing

    // UC-3: login válido – usernames aceptados con misma password
    @DataProvider(name = "uc3Users", parallel = true)
    public Object[][] uc3Users() {
        return new Object[][]{
                {"standard_user"},
//                {"locked_out_user"},
//                {"problem_user"},
//                {"performance_glitch_user"}
        };
    }
    // este DataProvider alimenta a el test shouldLoginSuccessfullyWithValidCredentials

    /**
     * UC-1: Login form con username y password vacíos.
     */
    @Test(dataProvider = "uc1Data")
    public void shouldShowErrorWhenCredentialsAreEmpty(String username,
                                                       String password,
                                                       String expectedErrorMessage) throws InterruptedException {
        // creamos un login page del login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();

        // Paso 1: escribir cualquier cosa
        loginPage.typeUsername(username);
        loginPage.typePassword(password);

        Thread.sleep(1000);

        // Paso 2: limpiar ambos campos
        loginPage.clearUsername();
        loginPage.clearPassword();
        Thread.sleep(1000);

        // DEBUG: asegurarnos de que realmente quedaron vacíos
        // obtiene lo que quedo en el input y lo limpia
        String usernameValue = loginPage.getUsernameValue();
        String passwordValue = loginPage.getPasswordValue();
        log.info("Valor username después de limpiar: '{}'", usernameValue);
        log.info("Valor password después de limpiar: '{}'", passwordValue);

        // si algún campo no está vacío lo vaciamos de nuevo
        if (!usernameValue.isEmpty()) {
            log.warn("Username no está vacío, lo limpio nuevamente");
            loginPage.clearUsername();
        }
        if (!passwordValue.isEmpty()) {
            log.warn("Password no está vacío, lo limpio nuevamente");
            loginPage.clearPassword();
        }

        // Paso 3: click en Login
        loginPage.clickLogin();

        // Paso 4: validar mensaje que aparece con el esperado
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

        // Escribo username y password, pero solo limpio password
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

