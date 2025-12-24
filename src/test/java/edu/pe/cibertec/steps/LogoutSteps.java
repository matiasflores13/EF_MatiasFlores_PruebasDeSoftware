package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.CatalogPage;
import edu.pe.cibertec.pages.HomePage;
import edu.pe.cibertec.pages.LoginPage;
import edu.pe.cibertec.pages.ProfilePage;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class LogoutSteps {

    private static AndroidDriver driver;
    private static LoginPage loginPage;
    private static HomePage homePage;
    private static ProfilePage profilePage;

    @Before("@logout")
    public void setUp() {
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        profilePage = new ProfilePage(driver);
    }

    @After("@logout")
    public void tearDown() {
        AppiumConfig.quitDriver();

    }

    @Given("Que el usuario esta logueado en la aplicacion")
    public void logueoLogout(){
        loginPage.enterEmail("admin@test.com");
        loginPage.enterPassword("123456");
        loginPage.clickLoginButton();

        boolean loginExitoso = homePage.isHomePageDisplayed();

        Assertions.assertTrue(loginExitoso, "ERROR: no se pudo hacer login");
    }

    @When("hace clic en el menu de usuario")
    public void haceClicEnELMenuDeUsuario(){
        homePage.clickProfileTab();
    }

    @And("hace clic en cerrar sesion")
    public void haceClicEnCerrarSesion(){
        profilePage.clicLogout();
        profilePage.confirmLogout();
    }

    @Then("deberia regresar a la pantalla de login")
    public void deberiaRegresarALaPantallaDeLogin(){
        Assertions.assertTrue(
                loginPage.isLoginPageDisplayed(),
                "ERROR: No se mostró la pantalla Login después del logout"
        );
    }

}
