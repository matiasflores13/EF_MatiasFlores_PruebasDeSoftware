package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.*;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class CatalogSteps {

    private static AndroidDriver driver;
    private static LoginPage loginPage;
    private static HomePage homePage;
    private static CatalogPage catalogPage;

    @Before("@catalogo")
    public void setUp() {
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        catalogPage = new CatalogPage(driver);
    }

    @After("@catalogo")
    public void tearDown() {
        AppiumConfig.quitDriver();

    }

    @Given("que el usuario esta logueado en la aplicacion")
    public void queElUsuarioEstaLogueadoEnLaAplicacion() {
        loginPage.enterEmail("admin@test.com");
        loginPage.enterPassword("123456");
        loginPage.clickLoginButton();

        boolean loginExitoso = homePage.isHomePageDisplayed();

        Assertions.assertTrue(loginExitoso, "ERROR: no se pudo hacer login");
    }

    @When("navega al catalogo de productos")
    public void navegaAlCatalogodeProductos() {
        homePage.clickCatalogTab();
    }

    @Then("deberia ver la lista de productos disponibles")
    public void seMuestraLaListaDeProductos() {
        boolean todosVisibles = catalogPage.ListadoDeProductosDisponible();
        Assertions.assertTrue(todosVisibles,"No todos los productos están visibles");
    }


    @Given("que el usuario esta en el catalogo")
    public void QueElUsuarioEstaEnElCatalogo() {
        loginPage.enterEmail("admin@test.com");
        loginPage.enterPassword("123456");
        loginPage.clickLoginButton();

        Assertions.assertTrue(
                homePage.isHomePageDisplayed(),
                "ERROR: No se mostró la pantalla Home después del login"
        );

        homePage.clickCatalogTab();

        Assertions.assertTrue(
                catalogPage.isCatalogPageDisplayed(),
                "ERROR: No se mostró la pantalla de Catálogo"
        );
    }

    @When("busca el producto {string}")
    public void buscaElProducto(String nombreProducto) {
        catalogPage.buscarProducto(nombreProducto);
    }

    @Then("deberia ver productos que contengan {string}")
    public void deberiaVerProductosQueContengan(String nombreProducto) {
        boolean resultadoCorrecto =
                catalogPage.productosContienenTexto(nombreProducto);

        Assertions.assertTrue(resultadoCorrecto,
                "ERROR: Los resultados no contienen el texto buscado");
    }

    @When("selecciona la categoria electronica")
    public void seleccionaLaCategoriaElectronica() {
        catalogPage.seleccionaCategoriaElectronica();
    }

    @Then("deberia ver la lista de productos electronicos")
    public void seMuestraLaListaDeProductosElectronicos() {
        boolean todosVisibles = catalogPage.ListadoDeProductosElectronicos();
        Assertions.assertTrue(todosVisibles,"No todos los productos electronicos están visibles");
    }

}
