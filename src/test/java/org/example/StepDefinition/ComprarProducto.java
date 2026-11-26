
package org.example.StepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.Questions.ResponseCode;
import org.example.Tasks.AgregarProducto;
import org.example.Tasks.RealizarCompra;
import org.example.Utils.PreAndProsCondition;
import org.example.Utils.ScreenShot;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;
import static org.hamcrest.CoreMatchers.equalTo;

public class ComprarProducto {

    @When("selecciona un producto")
    public void seleccionaUnProducto() {
        theActorInTheSpotlight().attemptsTo(
                AgregarProducto.alCarrito()
        );
    }

    @And("ingresa al carrito de compras")
    public void ingresaAlCarritoDeCompras() {
        theActorInTheSpotlight().attemptsTo(
                AgregarProducto.abrirCarrito()
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Carrito de compras");
    }

    @Then("se visualiza el producto {string} en el carrito")
    public void seVisualizaElProductoEnElCarrito(String producto) {
        theActorInTheSpotlight().should(
                seeThat(ResponseCode.productName(), equalTo(producto))
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Producto agregado");
    }

    @And("selecciona el boton Checkout")
    public void seleccionaElBotonCheckout() {
        theActorInTheSpotlight().attemptsTo(
                RealizarCompra.seleccionarCheckout()
        );
    }

    @And("ingresa el nombre {string} apellido {string} y codigo postal {string}")
    public void ingresaLosDatos(String nombre, String apellido, String codigo) {
        theActorInTheSpotlight().attemptsTo(
                RealizarCompra.ingresarDatos(nombre, apellido, codigo)
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Datos de compra");
    }

    @And("finaliza la compra")
    public void finalizaLaCompra() {
        theActorInTheSpotlight().attemptsTo(
                RealizarCompra.finalizarCompra()
        );
    }

    @Then("se muestra el mensaje de confirmacion {string}")
    public void seMuestraElMensajeDeConfirmacion(String mensaje) {
        theActorInTheSpotlight().should(
                seeThat(ResponseCode.confirmationMessage(), equalTo(mensaje))
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Compra exitosa");
    }


    @And("elimina el producto del carrito")
    public void eliminaElProductoDelCarrito() {
        theActorInTheSpotlight().attemptsTo(
                AgregarProducto.eliminarProducto()
        );
        ScreenShot.captureScreenshot(getDriver(),
                PreAndProsCondition.screenShot, "Producto eliminado");
    }

    @Then("el carrito contiene {int} productos")
    public void elCarritoContieneProductos(int cantidad) {
        theActorInTheSpotlight().should(
                seeThat(ResponseCode.cantidadProductos(), equalTo(cantidad))
        );
        ScreenShot.captureScreenshot(getDriver(),
                PreAndProsCondition.screenShot, "Carrito vacio");
    }

    @And("ingresa solamente el apellido {string} y codigo postal {string}")
    public void ingresaDatosIncompletos(String apellido, String codigo) {
        theActorInTheSpotlight().attemptsTo(
                RealizarCompra.ingresarDatosSinNombre(apellido, codigo)
        );
        ScreenShot.captureScreenshot(getDriver(),
                PreAndProsCondition.screenShot, "Datos incompletos");
    }

    @And("selecciona el boton Continue")
    public void seleccionaElBotonContinue() {
        theActorInTheSpotlight().attemptsTo(
                RealizarCompra.continuarCompra()
        );
    }

    @Then("se muestra el mensaje de error de compra {string}")
    public void seMuestraElMensajeDeErrorDeCompra(String mensaje) {
        theActorInTheSpotlight().should(
                seeThat(ResponseCode.errorMessage(), equalTo(mensaje))
        );
        ScreenShot.captureScreenshot(getDriver(),
                PreAndProsCondition.screenShot, "Error de compra");
    }

}
