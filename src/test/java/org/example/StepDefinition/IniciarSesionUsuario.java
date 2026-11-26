
package org.example.StepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import org.example.Questions.ResponseCode;
import org.example.Tasks.IniciarSesion;
import org.example.Tasks.NagivateHome;
import org.example.Utils.PreAndProsCondition;
import org.example.Utils.ScreenShot;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;
import static org.hamcrest.CoreMatchers.equalTo;

public class IniciarSesionUsuario {

    @Given("el {actor} esta en la pagina de inicio")
    public void elUsuarioEstaEnLaPaginaDeInicio(Actor actor) {
        actor.attemptsTo(NagivateHome.theHomePage());
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Pagina de inicio");
    }

    @And("ingresa un nombre de usuario {string} y contrasenia {string}")
    public void ingresaUnNombreDeUsuarioYContrasenia(String username, String password) {
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.ingresarCredenciales(username, password)
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Credenciales ingresadas");
    }

    @When("selecciona el boton Login")
    public void seleccionaElBotonLogin() {
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.seleccionarLogin()
        );
    }

    @Then("se realiza el inicio de sesion de manera exitosa")
    public void seRealizaElInicioDeSesionDeManeraExitosa() {
        theActorInTheSpotlight().should(
                seeThat(
                        ResponseCode.productsMessage(),
                        equalTo("Products")
                )
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Sesion exitosa");
    }

    @Then("se muestra un mensaje de error")
    public void seMuestraUnMensajeDeError() {
        theActorInTheSpotlight().should(
                seeThat(
                        ResponseCode.errorMessage(),
                        equalTo("Epic sadface: Username and password do not match any user in this service")
                )
        );
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.screenShot, "Mensaje de error");
    }
}
