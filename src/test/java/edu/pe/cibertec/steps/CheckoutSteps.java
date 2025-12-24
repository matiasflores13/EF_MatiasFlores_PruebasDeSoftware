package edu.pe.cibertec.steps;

import edu.pe.cibertec.config.AppiumConfig;
import edu.pe.cibertec.pages.*;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class CheckoutSteps {

    private static AndroidDriver driver;
    private static LoginPage loginPage;
    private static HomePage homePage;
    private static CatalogPage catalogPage;
    private static CartPage cartPage;
    private static CheckoutPage checkoutPage;
    private static ShippingPage shippingPage;


    @Before("@checkout")
    public void setUp() {
        driver = AppiumConfig.getDriver();
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        catalogPage = new CatalogPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
        shippingPage = new ShippingPage(driver);
    }

    @After("@checkout")
    public void tearDown() {
        AppiumConfig.quitDriver();

    }

    @Given("el usuario inicia sesion para realizar una compra")
    public void elUsuarioInicioSesionParaRealizarUnaCompra(){
        loginPage.enterEmail("admin@test.com");
        loginPage.enterPassword("123456");
        loginPage.clickLoginButton();

        boolean loginExitoso = homePage.isHomePageDisplayed();

        Assertions.assertTrue(loginExitoso,"ERROR: no se pudo hacer login");

    }

    @Given("que el usuario tiene productos en el carrito")
    public void elUsuarioTieneProductosEnElCarrito(){
        homePage.clickCatalogTab();
        catalogPage.addProductToCart();
        catalogPage.clickCartTab();

        Assertions.assertTrue(
                cartPage.isProductInCart("Laptop HP Pavilion"),
                "ERROR: No se agrego el producto al carrito"
        );
    }

    @When("procede al checkout")
    public void procedeAlCheckOut(){
        cartPage.clickProceedPay();
    }

    @And("ingresa los datos de envio")
    public void ingresalosDatosdeEnvio(){
        checkoutPage.enterCheckoutInformation();
    }

    @And("confirma la compra")
    public void confirmaLaCompra(){
        checkoutPage.clickConfirmButton();
    }

    @Then ("deberia ver el mensaje de compra existosa")
    public void  deberiaVerElMensajeDeCompraExitosa(){
        boolean compraexitosa = shippingPage.isBuyConfirmed();

        Assertions.assertTrue(compraexitosa,
                "ERROR: La compra no se realizo");
    }

    @Given("que el usuario tiene el carrito vacio")
    public void elUsuarioTieneElCarritoVacio(){
        homePage.clickCartTab();
    }

    @When("intenta proceder al checkout")
    public void intentaProcederAlCheckout(){
        cartPage.tryCheckoutwithEmptyCart();
    }

    @Then ("deberia ver mensaje de carrito vacio")
    public void  deberiaVerElMensajeDeCarritoVacio(){
        boolean carritovacio = cartPage.isCartEmpty();

        Assertions.assertTrue(carritovacio,
                "ERROR: Hay elementos en el carrito");
    }

    @And("ingresa datos de pago, mas no envio")
    public void ingresaLosDatosDePagoSinEnvio(){
        checkoutPage.clearDireccion();
        checkoutPage.clearCiudad();
        checkoutPage.clearCodPostal();
        checkoutPage.enterPayMethod();
    }

    @When("confirma la compra sin direccion")
    public void confirmaLaCompraSinDireccion(){
        checkoutPage.clickConfirmButton();
    }

    @Then("deberia ver el mensaje de la dirección es requerida")
    public void deberiaVerELMensajeDeLaDireccionEsRequerida(){
        boolean mensajeVisible = checkoutPage.obtainAdressRequiredMessage();

        Assertions.assertTrue(
                mensajeVisible,
                "ERROR: No se mostró el mensaje 'La dirección es requerida'"
        );
    }


}
